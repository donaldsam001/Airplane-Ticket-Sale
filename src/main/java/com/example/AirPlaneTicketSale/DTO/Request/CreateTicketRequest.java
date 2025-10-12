package com.example.AirPlaneTicketSale.DTO.Request;
import com.example.AirPlaneTicketSale.Entity.Booking;
import com.example.AirPlaneTicketSale.Entity.Flight;
import com.example.AirPlaneTicketSale.Entity.Passenger;
import com.example.AirPlaneTicketSale.Entity.TicketStatus;
import jakarta.persistence.*;
import lombok.*;

import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateTicketRequest {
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
