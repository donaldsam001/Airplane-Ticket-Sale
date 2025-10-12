package com.example.AirPlaneTicketSale.Mapper;
import com.example.AirPlaneTicketSale.DTO.Request.CreateFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.FlightResponse;
import com.example.AirPlaneTicketSale.Entity.Flight;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FlightMapper {
    Flight toFlight (CreateFlightRequest request);
    FlightResponse toFlightResponse(Flight flight);
}
