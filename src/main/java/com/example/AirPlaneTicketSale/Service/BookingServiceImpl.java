package com.example.AirPlaneTicketSale.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import com.example.AirPlaneTicketSale.DTO.Request.CancelRequest;
import com.example.AirPlaneTicketSale.DTO.Request.CreateBookingRequest;
import com.example.AirPlaneTicketSale.DTO.Request.PaymentRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.BookingResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.PaymentGatewayResponse;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Entity.PaymentConfirmation;
import com.example.AirPlaneTicketSale.Mapper.BookingMapper;
import com.example.AirPlaneTicketSale.Repository.*;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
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

    @Override
    public BookingResponse createBooking(
            String flightNumber,
            CreateBookingRequest request) {
        log.info("Booking...");
        Flight flight = flightRepository
                .findByFlightNumber(flightNumber)
                .orElseThrow(() -> new RuntimeException(
                        "Flight not found: " + flightNumber));

        User user = userRepository
                .findByEmail(request.getUser().getEmail())
                .orElseThrow(() -> new RuntimeException(
                        "User not found: " + request.getUser().getEmail()));

        String bookingCode = flightNumber + System.currentTimeMillis();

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
        booking.setTotalPrice(totalPrice);
        bookingRepository.save(booking);

        // ✅ Auto-create a pending payment
        PaymentRequest paymentRequest = new PaymentRequest();
        paymentRequest.setTransactionRef("TXN-" + System.currentTimeMillis());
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
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + bookingCode));

        // ✅ Delegate to PaymentService for confirmation logic
        paymentService.handlePaymentCallback(new PaymentGatewayResponse(
                confirmation.getTransactionRef(),
                confirmation.getPaymentMethod(),
                confirmation.getPaymentStatus(),
                confirmation.getGatewayResponse()));

        // 🔄 Refresh booking after payment update
        booking = bookingRepository
                .findByBookingCode(bookingCode)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found after update"));

        return booking;
    }

    @Override
    public Booking cancelBooking(String bookingCode, CancelRequest request) {
        return null;
    }

    @Override
    public Optional<Booking> getBookingByCode(String bookingCode) {
        return Optional.empty();
    }
}
