package com.example.AirPlaneTicketSale.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import com.example.AirPlaneTicketSale.DTO.Request.CancelRequest;
import com.example.AirPlaneTicketSale.DTO.Request.CreateBookingRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.BookingResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.PaymentGatewayResponse;
import com.example.AirPlaneTicketSale.Entity.PaymentConfirmation;
import com.example.AirPlaneTicketSale.Entity.*;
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
    public BookingResponse createBooking(CreateBookingRequest request) {
        log.info("Booking...");
        Flight flight = flightRepository.findByFlightNumber(request.getFlight().getFlightNumber())
                .orElseThrow(() -> new RuntimeException("Flight not found: " + request.getFlight().getFlightNumber()));

        User user = userRepository.findByEmail(request.getUser().getEmail())
                .orElseThrow(() -> new RuntimeException("User not found: " + request.getUser().getEmail()));

        Booking booking = bookingMapper.toBooking(request);
        booking.setBookedBy(user);
        booking.setFlight(flight);
        booking.setBookingCode(request.getBookingCode());
        booking.setCreatedAt(LocalDateTime.now());
        booking.setStatus(BookingStatus.CREATED);
        booking.setPaymentStatus(PaymentStatus.PENDING);
        booking.getPassengers().forEach(p -> p.setBooking(booking));
        bookingRepository.save(booking);

//        paymentService.initiatePayment(booking.getId(), null); // you can pass a PaymentRequest if needed

        return bookingMapper.toBookingResponse(booking);
    }

    @Override
    public Booking confirmBookingPayment(String bookingCode, PaymentConfirmation confirmation) {
        log.info("Confirming payment for booking {}", bookingCode);

        Booking booking = bookingRepository1.findByBookingCode(bookingCode)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + bookingCode));

        // ✅ Delegate to PaymentService for confirmation logic
        paymentService.handlePaymentCallback(
                new PaymentGatewayResponse(
                        confirmation.getTransactionRef(),
                        confirmation.getAmount(),
                        confirmation.getPaymentMethod(),
                        confirmation.getPaymentStatus(),
                        confirmation.getGatewayResponse()
                )
        );

        // 🔄 Refresh booking after payment update
        booking = bookingRepository.findByBookingCode(bookingCode)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found after update"));

        return booking;
    }

    /*
    @Override
    public Booking confirmBookingPayment(String bookingCode, PaymentConfirmation confirmation) {
        Booking booking = bookingRepository
                .findByBookingCode(bookingCode)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + bookingCode));

        if (confirmation.getPaymentStatus() != PaymentStatus.PAID) {
            booking.setPaymentStatus(PaymentStatus.FAILED);
            return bookingRepository.save(booking);
        }

        // Record the payment
        Payment payment = new Payment();
        payment.setTransactionRef(confirmation.getTransactionRef());
        payment.setBooking(booking);
        payment.setAmount(confirmation.getAmount());
        payment.setPaymentMethod(confirmation.getPaymentMethod());
        payment.setStatus(confirmation.getPaymentStatus());
        payment.setPaidAt(confirmation.getPaidAt());
        payment.setGatewayResponse(confirmation.getGatewayResponse());
        paymentRepository.save(payment);

        // Update booking payment status
        booking.setPaymentStatus(PaymentStatus.PAID);
        booking.setStatus(BookingStatus.CONFIRMED);

        // Issue tickets for each passenger
        booking.getPassengers().forEach(passenger -> {
            Ticket ticket = new Ticket();
            ticket.setTicketNumber(UUID.randomUUID().toString());
            ticket.setBooking(booking);
            ticket.setFlight(booking.getFlight());
            ticket.setPassenger(passenger);
            ticket.setPrice(confirmation
                    .getAmount()
                    .divide(BigDecimal.valueOf(booking.getPassengers().size())));
            ticket.setStatus(TicketStatus.ISSUED);
            ticket.setIssuedAt(LocalDateTime.now());
            ticketRepository.save(ticket);
        });

        // Decrease available seats on the flight
        Flight flight = booking.getFlight();
        flight.setAvailableSeats(
                flight.getAvailableSeats() - booking.getPassengers().size());
        flightRepository.save(flight);

        return bookingRepository.save(booking);
    }
    */


    @Override
    public Booking cancelBooking(String bookingCode, CancelRequest request) {
        return null;
    }

    @Override
    public Optional<Booking> getBookingByCode(String bookingCode) {
        return Optional.empty();
    }
}
