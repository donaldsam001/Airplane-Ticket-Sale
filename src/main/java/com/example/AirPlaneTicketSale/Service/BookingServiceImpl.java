package com.example.AirPlaneTicketSale.Service;


import com.example.AirPlaneTicketSale.DTO.Request.CancelRequest;
import com.example.AirPlaneTicketSale.DTO.Request.CreateBookingRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.PaymentConfirmation;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;
    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;

    @Override
    public Booking createBooking(CreateBookingRequest request) {
        return null;
    }

    @Override
    public Booking confirmBookingPayment(String bookingCode, PaymentConfirmation confirmation) {
        Booking booking = bookingRepository.findByBookingCode(bookingCode)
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
            ticket.setPrice(confirmation.getAmount()
                    .divide(BigDecimal.valueOf(booking.getPassengers().size())));
            ticket.setStatus(TicketStatus.ISSUED);
            ticket.setIssuedAt(LocalDateTime.now());
            ticketRepository.save(ticket);
        });

        // Decrease available seats on the flight
        Flight flight = booking.getFlight();
        flight.setAvailableSeats(flight.getAvailableSeats() - booking.getPassengers().size());
        flightRepository.save(flight);

        return bookingRepository.save(booking);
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
