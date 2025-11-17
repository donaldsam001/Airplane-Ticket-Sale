package com.example.AirPlaneTicketSale.Repository;

import java.util.Optional;

import com.example.AirPlaneTicketSale.DTO.Request.CancelRequest;
import com.example.AirPlaneTicketSale.DTO.Request.CreateBookingRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.BookingResponse;
import com.example.AirPlaneTicketSale.Entity.Booking;

public interface BookingService {
    BookingResponse createBooking(
            String flightNumber, CreateBookingRequest request); // creates booking with passengers, status CREATED

    BookingResponse cancelBooking(String bookingCode, CancelRequest request); // handles refunds, seat restock

    Optional<Booking> getBookingByCode(String bookingCode);
}
