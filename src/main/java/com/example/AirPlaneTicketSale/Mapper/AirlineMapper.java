package com.example.AirPlaneTicketSale.Mapper;

import com.example.AirPlaneTicketSale.DTO.Request.CreateAirlineRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.AirlineResponse;
import com.example.AirPlaneTicketSale.Entity.Airline;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AirlineMapper {
    Airline toAirline(CreateAirlineRequest request);

    AirlineResponse toAirlineResponse(Airline airline);
}
