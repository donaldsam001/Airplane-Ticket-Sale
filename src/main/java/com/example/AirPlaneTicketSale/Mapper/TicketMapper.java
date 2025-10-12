package com.example.AirPlaneTicketSale.Mapper;
import com.example.AirPlaneTicketSale.DTO.Request.CreateTicketRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.TicketResponse;
import com.example.AirPlaneTicketSale.Entity.Ticket;
import com.example.AirPlaneTicketSale.Repository.TicketRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TicketMapper {
    Ticket toTicket(CreateTicketRequest request);
    TicketResponse toTicketResponse(Ticket ticket);
}
