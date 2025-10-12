package com.example.AirPlaneTicketSale.DTO.Request;
import com.example.AirPlaneTicketSale.Entity.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateFlightRequest {
    String flightNumber;
    Airport departureAirport;
    Airport destinationAirport;
    LocalDateTime departureTime;
    LocalDateTime arrivalTime;
    Airline airline;
    Aircraft aircraft;
    // standard base price for an adult in the default class; use pricing rules in services for class/discounts
    BigDecimal basePrice;
    // total seats (from aircraft ideally) and available seats
    Integer totalSeats;
    Integer availableSeats;
    String fareRules; // could store JSON describing fare classes
//    List<Booking> bookings;
//    List<Ticket> tickets;
}
