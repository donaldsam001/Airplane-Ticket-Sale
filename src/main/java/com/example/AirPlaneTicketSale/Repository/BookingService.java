package com.example.AirPlaneTicketSale.Repository;

import com.example.AirPlaneTicketSale.DTO.Request.CancelRequest;
import com.example.AirPlaneTicketSale.DTO.Request.CreateBookingRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.PaymentConfirmation;
import com.example.AirPlaneTicketSale.Entity.Booking;

import java.util.Optional;

public interface BookingService {
    Booking createBooking(CreateBookingRequest request); // creates booking with passengers, status CREATED
    Booking confirmBookingPayment(String bookingCode, PaymentConfirmation confirmation); // handles payment callback, issues tickets
    Booking cancelBooking(String bookingCode, CancelRequest request); // handles refunds, seat restock
    Optional<Booking> getBookingByCode(String bookingCode);
}
