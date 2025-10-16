package com.example.AirPlaneTicketSale.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.AirPlaneTicketSale.DTO.Request.PaymentRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.PaymentGatewayResponse;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Repository.*;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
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

    @Override
    public Payment initiatePayment(Long bookingId, PaymentRequest request) {
        Booking booking = bookingRepository
                .findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        Payment payment = Payment.builder()
                .booking(booking)
                .transactionRef(request.getTransactionRef())
                .amount(request.getAmount())
                .paymentMethod(request.getPaymentMethod())
                .status(PaymentStatus.PENDING)
                .gatewayResponse(request.getGatewayResponse())
                .build();

        paymentRepository.save(payment);

        // (Optional) call external gateway or return redirect URL
        // e.g., return new PaymentGatewayResponse("https://gateway.com/pay?ref=" + request.getTransactionRef());

        return payment;
    }

    @Override
    public Payment handlePaymentCallback(PaymentGatewayResponse response) {
        Payment payment = paymentRepository
                .findByTransactionRef(response.getTransactionRef())
                .orElseThrow(() -> new IllegalArgumentException("Invalid transaction reference"));

        if (payment.getStatus() != PaymentStatus.PENDING) {
            log.info("Payment {} already processed, skipping.", response.getTransactionRef());
            return payment; // Idempotent: do not reprocess
        }

        //        if (response.isSuccess()) {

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
                    .passenger(passenger)
                    .seatNumber(seatNumber)
                    .price(payment.getAmount().divide(BigDecimal.valueOf(usedSeats))) // equally divided per passenger
                    .status(TicketStatus.ISSUED)
                    .issuedAt(LocalDateTime.now())
                    .build();

            ticketRepository.save(ticket);
        });

        //        // Issue tickets (same as your logic)
        //        booking.getPassengers().forEach(p -> {
        //            Ticket ticket = new Ticket(booking.getBookingCode(),flight.getFlightNumber(),
        //                    seatNumber);
        //            ticketRepository.save(ticket);
        //        });
        //        }

        //        else {
        //            payment.setStatus(PaymentStatus.FAILED);
        //            paymentRepository.save(payment);
        //
        //            Booking booking = payment.getBooking();
        //            booking.setPaymentStatus(PaymentStatus.FAILED);
        //            bookingRepository.save(booking);
        //        }

        return payment;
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
