package com.example.AirPlaneTicketSale.Mapper;
import com.example.AirPlaneTicketSale.DTO.Request.CreateAirportRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.AirportResponse;
import com.example.AirPlaneTicketSale.Entity.Airport;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AirportMapper {
    Airport toAirport(CreateAirportRequest request);
    AirportResponse toAirportResponse(Airport airport);
}
