package com.example.AirPlaneTicketSale.Mapper;

import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.CreateBookingRequest;
import com.example.AirPlaneTicketSale.DTO.Request.PassengerRequest;
import com.example.AirPlaneTicketSale.DTO.Request.UpdateBookingRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.BookingResponse;
import com.example.AirPlaneTicketSale.Entity.Booking;
import com.example.AirPlaneTicketSale.Entity.Passenger;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BookingMapper {
    // ✅ Define custom method to map one passenger
    Passenger toPassenger(PassengerRequest request);

    // ✅ Map a list of PassengerRequest to Passenger
    List<Passenger> toPassengers(List<PassengerRequest> requests);

    @Mapping(target = "seatType", source = "seatType")
    @Mapping(target = "passengers", source = "passengers")
    Booking toBooking(CreateBookingRequest request);

    BookingResponse toBookingResponse(Booking booking);

    void updateBooking(@MappingTarget Booking booking, UpdateBookingRequest request);
}
