package com.example.AirPlaneTicketSale.Mapper;

import com.example.AirPlaneTicketSale.DTO.Request.CreateFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Request.UpdateFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.FlightResponse;
import com.example.AirPlaneTicketSale.Entity.Flight;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface FlightMapper {
    Flight toFlight(CreateFlightRequest request);

    FlightResponse toFlightResponse(Flight flight);

    void updateFlight(@MappingTarget Flight flight, UpdateFlightRequest request);
}
