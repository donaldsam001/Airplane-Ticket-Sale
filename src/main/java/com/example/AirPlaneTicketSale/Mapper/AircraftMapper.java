package com.example.AirPlaneTicketSale.Mapper;

import com.example.AirPlaneTicketSale.DTO.Request.CreateAircraftRequest;
import com.example.AirPlaneTicketSale.DTO.Request.UpdateAircraftRequest;
import com.example.AirPlaneTicketSale.DTO.Request.UpdateAirlineRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.AircraftResponse;
import com.example.AirPlaneTicketSale.Entity.Aircraft;
import com.example.AirPlaneTicketSale.Entity.Airline;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import javax.xml.stream.events.StartDocument;

@Mapper(componentModel = "spring")
public interface AircraftMapper {
    Aircraft toAircraft(CreateAircraftRequest request);

    AircraftResponse toAircraftResponse(Aircraft aircraft);

//    @Mapping(target = "id", ignore = true)
    void updateAircraft(@MappingTarget Aircraft aircraft, UpdateAircraftRequest request);
}
