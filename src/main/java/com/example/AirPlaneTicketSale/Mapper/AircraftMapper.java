package com.example.AirPlaneTicketSale.Mapper;
import com.example.AirPlaneTicketSale.DTO.Request.CreateAircraftRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.AircraftResponse;
import com.example.AirPlaneTicketSale.Entity.Aircraft;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AircraftMapper {
    Aircraft toAircraft(CreateAircraftRequest request);
    AircraftResponse toAircraftResponse(Aircraft aircraft);
}
