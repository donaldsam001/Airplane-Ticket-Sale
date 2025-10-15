package com.example.AirPlaneTicketSale.Service;

import com.example.AirPlaneTicketSale.DTO.Request.PaymentRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.PaymentGatewayResponse;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Repository.*;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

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
        Booking booking = bookingRepository.findById(bookingId)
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
        Payment payment = paymentRepository.findByTransactionRef(response.getTransactionRef())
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

        // Issue tickets (same as your logic)
        booking.getPassengers().forEach(p -> {
            Ticket ticket = new Ticket();
            ticketRepository.save(ticket);
        });

        Flight flight = booking.getFlight();
        flight.setAvailableSeats(flight.getAvailableSeats() - booking.getPassengers().size());
        flightRepository.save(flight);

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
}