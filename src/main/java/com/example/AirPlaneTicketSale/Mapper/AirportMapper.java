package com.example.AirPlaneTicketSale.Mapper;

import com.example.AirPlaneTicketSale.DTO.Request.CreateAirportRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.AirportResponse;
import com.example.AirPlaneTicketSale.Entity.Airport;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AirportMapper {
    Airport toAirport(CreateAirportRequest request);

    AirportResponse toAirportResponse(Airport airport);
}
