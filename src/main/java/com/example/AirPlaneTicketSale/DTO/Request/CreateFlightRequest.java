package com.example.AirPlaneTicketSale.DTO.Request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.AirPlaneTicketSale.DTO.Enums.FlightStatus;
import com.example.AirPlaneTicketSale.Entity.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateFlightRequest {
    String flightNumber;
    LocalDateTime departureTime;
    LocalDateTime arrivalTime;

    BigDecimal basePrice;
    Integer availableSeats;
    String fareRules; // could store JSON describing fare classes
    FlightStatus flightStatus;

    //    Airport departureAirport;
    //    Airport destinationAirport;
    //    Airline airline;
    //    Aircraft aircraft;
    // standard base price for an adult in the default class; use pricing rules in services for class/discounts

    // total seats (from aircraft ideally) and available seats

    //    List<Booking> bookings;
    //    List<Ticket> tickets;
}
