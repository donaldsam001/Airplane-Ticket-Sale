package com.example.AirPlaneTicketSale.DTO.Respone;

import com.example.AirPlaneTicketSale.Entity.Booking;
import com.example.AirPlaneTicketSale.Entity.Flight;
import com.example.AirPlaneTicketSale.Entity.Passenger;
import com.example.AirPlaneTicketSale.Entity.TicketStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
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
