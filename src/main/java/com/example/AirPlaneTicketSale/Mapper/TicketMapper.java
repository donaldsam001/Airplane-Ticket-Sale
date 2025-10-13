package com.example.AirPlaneTicketSale.Mapper;

import com.example.AirPlaneTicketSale.DTO.Request.CreateTicketRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.TicketResponse;
import com.example.AirPlaneTicketSale.Entity.Ticket;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TicketMapper {
    Ticket toTicket(CreateTicketRequest request);

    TicketResponse toTicketResponse(Ticket ticket);
}
