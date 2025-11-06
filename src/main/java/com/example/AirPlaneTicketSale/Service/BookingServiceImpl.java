package com.example.AirPlaneTicketSale.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Optional;

import com.example.AirPlaneTicketSale.DTO.Enums.BookingStatus;
import com.example.AirPlaneTicketSale.DTO.Enums.PaymentMethod;
import com.example.AirPlaneTicketSale.DTO.Enums.PaymentStatus;
import com.example.AirPlaneTicketSale.DTO.Request.*;
import com.example.AirPlaneTicketSale.DTO.Respone.BookingResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.PaymentGatewayResponse;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Entity.PaymentConfirmation;
import com.example.AirPlaneTicketSale.Exception.AppException;
import com.example.AirPlaneTicketSale.Exception.ErrorCode;
import com.example.AirPlaneTicketSale.Mapper.BookingMapper;
import com.example.AirPlaneTicketSale.Repository.*;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BookingServiceImpl implements BookingService {
    UserRepository userRepository;
    BookingRepository bookingRepository;
    BookingRepository bookingRepository1;
    PaymentRepository paymentRepository;
    TicketRepository ticketRepository;
    FlightRepository flightRepository;
    BookingMapper bookingMapper;
    PaymentService paymentService;
    PaymentServiceImpl paymentServiceImpl;


    @Override
    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'MANAGER', 'SALE_AGENT')")
    public BookingResponse createBooking(String flightNumber, CreateBookingRequest request) {

        log.info("Booking...");
        Flight flight = flightRepository.findByFlightNumber(flightNumber)
                .orElseThrow(() -> new AppException(ErrorCode.FLIGHT_NOT_FOUND));

        User user = userRepository
                .findByEmail(request.getUser().getEmail())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        String bookingCode = flightNumber + "-" + System.currentTimeMillis();
        if(bookingRepository.findByBookingCode(bookingCode).isPresent()){
            throw new AppException(ErrorCode.BOOKING_EXISTED);
        }

        Booking booking = bookingMapper.toBooking(request);
        booking.setBookedBy(user);
        booking.setFlight(flight);
        booking.setBookingCode(bookingCode);
        booking.setCreatedAt(LocalDateTime.now());
        booking.setStatus(BookingStatus.CREATED);
        booking.setPaymentStatus(PaymentStatus.PENDING);
        booking.getPassengers().forEach(p -> p.setBooking(booking));

        // ✅ Calculate total price
        int passengerCount = booking.getPassengers().size();
        BigDecimal totalPrice = flight.getBasePrice()
                .multiply(BigDecimal.valueOf(passengerCount));
        if (totalPrice == null || totalPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new AppException(ErrorCode.INVALID_PRICE);
        }

        booking.setTotalPrice(totalPrice);
        bookingRepository.save(booking);

        // ✅ Auto-create a pending payment
        PaymentRequest paymentRequest = new PaymentRequest();
        String transactionRef = booking.getBookingCode() + "-"+ System.currentTimeMillis();
        if (paymentRepository.findByTransactionRef(transactionRef).isPresent()){
            throw new AppException(ErrorCode.PAYMENT_EXISTED);
        }
        paymentRequest.setTransactionRef(transactionRef);
        paymentRequest.setPaymentMethod(PaymentMethod.CREDIT_CARD); // or default
        paymentRequest.setGatewayResponse("Awaiting client payment");

        paymentService.initiatePayment(booking.getId(), paymentRequest);

        log.info("Booking created with pending payment initialized.");

        return bookingMapper.toBookingResponse(booking);
    }

    @Override
    public Booking confirmBookingPayment(String bookingCode, PaymentConfirmation confirmation) {
        log.info("Confirming payment for booking {}", bookingCode);

        Booking booking = bookingRepository1
                .findByBookingCode(bookingCode)
                .orElseThrow(() -> new AppException(ErrorCode.BOOKING_NOT_FOUND));

        Payment payment = paymentRepository
                .findByTransactionRef(confirmation.getTransactionRef())
                .orElseThrow(()->new AppException(ErrorCode.PAYMENT_NOT_FOUND));

        // ✅ Delegate to PaymentService for confirmation logic
        paymentService.handlePaymentCallback(payment.getTransactionRef(), new PaymentGatewayResponse(
                confirmation.getPaymentMethod(),
                confirmation.getPaymentStatus(),
                confirmation.getGatewayResponse()));

        // 🔄 Refresh booking after payment update
        booking = bookingRepository
                .findByBookingCode(bookingCode)
                .orElseThrow(() -> new AppException(ErrorCode.BOOKING_NOT_FOUND));

        return booking;
    }


    @Override
    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'MANAGER', 'SALE_AGENT')")
    public BookingResponse cancelBooking(String bookingCode, CancelRequest request) {
        Booking booking = bookingRepository.findByBookingCode(bookingCode)
                .orElseThrow(()-> new AppException(ErrorCode.BOOKING_NOT_FOUND));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String emailFromToken = authentication.getName();
        log.info("Authenticated email: {}", emailFromToken);

        // Load current user from DB to check role
        User currentUser = userRepository.findByEmail(emailFromToken)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        // Check if user has elevated roles
        boolean isAdminOrStaff = currentUser.getRoles() != null &&
                currentUser.getRoles().stream()
                        .map(Role::getName)
                        .anyMatch(role ->
                                "ADMIN".equals(role) ||
                                        "MANAGER".equals(role) ||
                                        "SALE_AGENT".equals(role));

        // Only allow USER to modify their own booking
        boolean ownsBooking = currentUser.getBookings() != null &&
                currentUser.getBookings().stream()
                        .anyMatch(b -> b.getId().equals(booking.getId()));

        if (!isAdminOrStaff && !ownsBooking) {
            log.warn("Access denied: {} tried to cancel booking {}", emailFromToken, bookingCode);
            throw new AccessDeniedException("You do not have permission to cancel this booking");
        }


        booking.setStatus(BookingStatus.CANCELLED);

        // Handle refund if payment was already completed
        if (booking.getPaymentStatus() == PaymentStatus.PAID) {
            // Find the most recent payment for this booking
            Payment latestPayment = booking.getPayments().stream()
                    .sorted((a, b) -> b.getPaidAt() != null ? b.getPaidAt().compareTo(a.getPaidAt()) : -1)
                    .findFirst()
                    .orElseThrow(() -> new AppException(ErrorCode.PAYMENT_NOT_FOUND));

            log.info("Refunding payment: {}", latestPayment.getTransactionRef());
            paymentServiceImpl.refunded(latestPayment.getTransactionRef());
        }

//        if(booking.getPaymentStatus() == PaymentStatus.PAID){
//            Payment payment = booking.getPayments();
//            payment = paymentService.refunded(payment.getTransactionRef());
//            paymentRepository.save(payment);
//        }

//        return booking;
        return bookingMapper.toBookingResponse(booking);
    }

    @Override
    public Optional<Booking> getBookingByCode(String bookingCode) {
        return Optional.empty();
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'MANAGER', 'SALE_AGENT')")
    public BookingResponse updateBooking(String code, UpdateBookingRequest request) {
        Booking booking = bookingRepository.findByBookingCode(code)
                .orElseThrow(() -> new AppException(ErrorCode.BOOKING_NOT_FOUND));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String emailFromToken = authentication.getName();
        log.info("Authenticated email: {}", emailFromToken);

        // Load current user from DB to check role
        User currentUser = userRepository.findByEmail(emailFromToken)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        // Check if user has elevated roles
        boolean isAdminOrStaff = currentUser.getRoles() != null &&
                currentUser.getRoles().stream()
                        .map(Role::getName)
                        .anyMatch(role ->
                                "ADMIN".equals(role) ||
                                        "MANAGER".equals(role) ||
                                        "SALE_AGENT".equals(role));

        // Only allow USER to modify their own booking
        boolean ownsBooking = currentUser.getBookings() != null &&
                currentUser.getBookings().stream()
                        .anyMatch(b -> b.getId().equals(booking.getId()));

        if (!isAdminOrStaff && !ownsBooking) {
            log.warn("Access denied: {} tried to update booking {}", emailFromToken, code);
            throw new AccessDeniedException("You do not have permission to update this booking");
        }

        log.info("update....");
        bookingMapper.updateBooking(booking, request);

        // detach bản cũ
        for (Passenger old : booking.getPassengers()) {
            old.setBooking(null);
        }
        booking.getPassengers().clear();

        // ép Hibernate flush DELETE ngay lập tức
        bookingRepository.saveAndFlush(booking);

        // Add new ones
        for (PassengerRequest pr : request.getPassengers()) {
            Passenger p = Passenger.builder()
                    .firstName(pr.getFirstName())
                    .lastName(pr.getLastName())
                    .passengerType(pr.getPassengerType())
                    .dateOfBirth(pr.getDateOfBirth())
                    .passportNumber(pr.getPassportNumber())
                    .nationality(pr.getNationality())
                    .build();

            p.setBooking(booking);          // ĐẶT CHIỀU CON TRƯỚC
            booking.getPassengers().add(p); // rồi thêm vào danh sách cha
        }


        booking.setStatus(request.getStatus());
        return bookingMapper.toBookingResponse(bookingRepository.save(booking));
    }
}
