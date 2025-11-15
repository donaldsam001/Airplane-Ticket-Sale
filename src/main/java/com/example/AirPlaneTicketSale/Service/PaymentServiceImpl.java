package com.example.AirPlaneTicketSale.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Enums.BookingStatus;
import com.example.AirPlaneTicketSale.DTO.Enums.PaymentMethod;
import com.example.AirPlaneTicketSale.DTO.Enums.PaymentStatus;
import com.example.AirPlaneTicketSale.DTO.Enums.TicketStatus;
import com.example.AirPlaneTicketSale.DTO.Request.PaymentRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.PaymentGatewayResponse;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Exception.AppException;
import com.example.AirPlaneTicketSale.Exception.ErrorCode;
import com.example.AirPlaneTicketSale.Repository.*;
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
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PaymentServiceImpl implements PaymentService {
    BookingRepository bookingRepository;
    PaymentRepository paymentRepository;
    TicketRepository ticketRepository;
    FlightRepository flightRepository;
    UserRepository userRepository;

    @Override
    public Payment initiatePayment(Long bookingId, PaymentRequest request) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        if (request == null) {
            request = new PaymentRequest();
            String transactionRef = booking.getBookingCode() + "-"+ System.currentTimeMillis();
            if (paymentRepository.findByTransactionRef(transactionRef).isPresent()){
                throw new AppException(ErrorCode.PAYMENT_EXISTED);
            }
            request.setTransactionRef(transactionRef);
            request.setPaymentMethod(PaymentMethod.CREDIT_CARD);
            request.setGatewayResponse("Auto-created pending payment");
        }

        Payment payment = Payment.builder()
                .booking(booking)
                .transactionRef(request.getTransactionRef())
                .amount(booking.getTotalPrice())
//                .amount(totalAmount)
                .paymentMethod(request.getPaymentMethod())
                .status(PaymentStatus.PENDING)
                .gatewayResponse(request.getGatewayResponse())
                .build();

        return paymentRepository.save(payment);
    }


    @Override
    @PreAuthorize("hasAuthority('PAYMENT_PROCESS')")
    public Payment handlePaymentCallback(String transactionRef, PaymentGatewayResponse response) {
        Payment payment = paymentRepository
                .findByTransactionRef(transactionRef)
                .orElseThrow(() -> new AppException(ErrorCode.PAYMENT_NOT_FOUND));

        if (payment.getStatus() != PaymentStatus.PENDING) {
            log.info("Payment {} already processed, skipping.", transactionRef);
            return payment; // Idempotent: do not reprocess
        }

        payment.setPaymentMethod(response.getPaymentMethod());
        payment.setStatus(response.getStatus());
        payment.setPaidAt(LocalDateTime.now());
        payment.setGatewayResponse(response.getGatewayResponse());
        paymentRepository.save(payment);

        // Update booking and issue tickets
        Booking booking = payment.getBooking();
        booking.setPaymentStatus(PaymentStatus.PAID);
        booking.setStatus(BookingStatus.CONFIRMED);
        bookingRepository.save(booking);

        // Update flight seat availability
        Flight flight = booking.getFlight();
        int usedSeats = booking.getPassengers().size();
        flight.setAvailableSeats(flight.getAvailableSeats() - usedSeats);
        flightRepository.save(flight);

        // 🎟️ Generate tickets for each passenger
        booking.getPassengers().forEach(passenger -> {
            String ticketNumber = generateTicketNumber(); // unique ticket ID
            String seatNumber = assignSeat(flight); // optional (implement below)

            Ticket ticket = Ticket.builder()
                    .ticketNumber(ticketNumber)
                    .booking(booking)
                    .flight(flight)
                    .seatType(booking.getSeatType())
                    .passenger(passenger)
                    .seatNumber(seatNumber)
                    .price(payment.getAmount().divide(BigDecimal.valueOf(usedSeats))) // equally divided per passenger
                    .status(TicketStatus.ISSUED)
                    .issuedAt(LocalDateTime.now())
                    .build();

            ticketRepository.save(ticket);
        });

        return payment;
    }

    @Override
    @PreAuthorize("hasAuthority('PAYMENT_PROCESS')")
    public Payment refunded(String transactionRef){
        Payment payment = paymentRepository
                .findByTransactionRef(transactionRef)
                .orElseThrow(() -> new AppException(ErrorCode.PAYMENT_NOT_FOUND));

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
        Booking booking = payment.getBooking();

        // Only allow USER to modify their own booking
        boolean ownsBooking = currentUser.getBookings() != null &&
                currentUser.getBookings().stream()
                        .anyMatch(b -> b.getId().equals(booking.getId()));

        if (!isAdminOrStaff && !ownsBooking) {
            log.warn("Access denied: {} tried to refund payment has transactionRef {}", emailFromToken, transactionRef);
            throw new AccessDeniedException("You do not have permission to cancel this booking");
        }

        payment.setStatus(PaymentStatus.REFUNDED);
        payment.setPaidAt(LocalDateTime.now());
        payment.setGatewayResponse("Refunded payment.");
        paymentRepository.save(payment);

        // Update booking and issue tickets
//        booking = payment.getBooking();
        booking.setPaymentStatus(payment.getStatus());
        bookingRepository.save(booking);

        // Update flight seat availability
        Flight flight = booking.getFlight();
        int usedSeats = booking.getPassengers().size();
        flight.setAvailableSeats(flight.getAvailableSeats() + usedSeats);
        flightRepository.save(flight);

        booking.getPassengers().forEach(passenger -> {
            Ticket ticket = ticketRepository.findByPassenger(passenger)
                    .orElseThrow(()-> new AppException(ErrorCode.PASSENGER_NOT_FOUND));
            ticket.setStatus(TicketStatus.REFUNDED);
            ticket.setIssuedAt(LocalDateTime.now());
            ticketRepository.save(ticket);
        });

        return payment;
    }

    @PreAuthorize("hasRole('ADMIN')")
    public List<Payment> getPayments() {
        return paymentRepository.findAll();
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    public List<Payment> getMyPayments() {
        log.info("Getting my payments...");

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String emailFromToken = authentication.getName();
        log.info("Authenticated email: {}", emailFromToken);

        // Find current user
        User currentUser = userRepository.findByEmail(emailFromToken)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        // Find bookings made by this user
        List<Booking> bookings = bookingRepository.findByBookedBy(currentUser);
        if (bookings.isEmpty()) {
            throw new AppException(ErrorCode.BOOKING_NOT_FOUND);
        }

        // Find payments linked to those bookings
        List<Payment> payments = paymentRepository.findByBookingIn(bookings);
        if (payments.isEmpty()) {
            throw new AppException(ErrorCode.PAYMENT_NOT_FOUND);
        }

        log.info("Found {} payments for user {}", payments.size(), currentUser.getEmail());
        return payments;
    }

    private String generateTicketNumber() {
        return "TKT-" + System.currentTimeMillis() + "-" + (int) (Math.random() * 1000);
    }

    private String assignSeat(Flight flight) {
        // Simplest example: assign next available seat (you can store seat map if needed)
        int totalSeats = flight.getTotalSeats();
        int usedSeats = totalSeats - flight.getAvailableSeats();
        return String.format("%dA", usedSeats + 1);
    }
}
