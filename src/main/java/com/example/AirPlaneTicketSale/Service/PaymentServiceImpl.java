package com.example.AirPlaneTicketSale.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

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
                .paymentMethod(request.getPaymentMethod())
                .status(PaymentStatus.PENDING)
                .gatewayResponse(request.getGatewayResponse())
                .build();

        return paymentRepository.save(payment);
    }


    @Override
    public Payment handlePaymentCallback(String transactionRef, PaymentGatewayResponse response) {
        Payment payment = paymentRepository
                .findByTransactionRef(transactionRef)
                .orElseThrow(() -> new AppException(ErrorCode.PAYMENT_NOT_FOUND));

        if (payment.getStatus() != PaymentStatus.PENDING) {
            log.info("Payment {} already processed, skipping.", transactionRef);
            return payment; // Idempotent: do not reprocess
        }

        //        if (response.isSuccess()) {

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
    public Payment refunded(String transactionRef){
        Payment payment = paymentRepository
                .findByTransactionRef(transactionRef)
                .orElseThrow(() -> new AppException(ErrorCode.PAYMENT_NOT_FOUND));

        payment.setStatus(PaymentStatus.REFUNDED);
        payment.setPaidAt(LocalDateTime.now());
        payment.setGatewayResponse("Refunded payment.");
        paymentRepository.save(payment);

        // Update booking and issue tickets
        Booking booking = payment.getBooking();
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
