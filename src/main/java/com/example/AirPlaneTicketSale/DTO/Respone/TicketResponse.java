package com.example.AirPlaneTicketSale.DTO.Respone;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.AirPlaneTicketSale.DTO.Enums.TicketStatus;
import com.example.AirPlaneTicketSale.Entity.Booking;
import com.example.AirPlaneTicketSale.Entity.Flight;
import com.example.AirPlaneTicketSale.Entity.Passenger;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TicketResponse {
    String ticketNumber;
    Booking booking;
    Flight flight;
    Passenger passenger;
    // seat assigned (e.g., "12A"). For no-seat bookings this can be null
    String seatNumber;
    // fare paid for this ticket
    BigDecimal price;
    TicketStatus status; // ISSUED, CANCELLED, REFUNDED, USED
    LocalDateTime issuedAt;
}
