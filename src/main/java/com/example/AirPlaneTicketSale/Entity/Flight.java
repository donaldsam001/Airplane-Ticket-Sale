package com.example.AirPlaneTicketSale.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

import com.example.AirPlaneTicketSale.DTO.Enums.FlightStatus;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "flights",
        indexes = {
            @Index(columnList = "flightNumber"),
            @Index(columnList = "departureTime"),
            @Index(columnList = "departure_airport_id, destination_airport_id")
        })
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    // Business flight number (e.g., TG102)
    @Column(nullable = false, unique = true)
    String flightNumber;

    @ManyToOne(optional = false)
    @JoinColumn(name = "departure_airport_id")
    Airport departureAirport;

    @ManyToOne(optional = false)
    @JoinColumn(name = "destination_airport_id")
    Airport destinationAirport;

    @Column(nullable = false)
    LocalDateTime departureTime;

    @Column(nullable = false)
    LocalDateTime arrivalTime;

    @ManyToOne
    @JoinColumn(name = "airline_id")
    @JsonBackReference("airline-flights") // child → parent
    Airline airline;

    @ManyToOne
    @JoinColumn(name = "aircraft_id")
    @JsonBackReference("aircraft-flights") // child → parent
    Aircraft aircraft;

    // standard base price for an adult in the default class; use pricing rules in services for class/discounts
//    @Column(nullable = false, precision = 10, scale = 2)
//    BigDecimal basePrice;

    // total seats (from aircraft ideally) and available seats
    Integer totalSeats;
    Integer availableSeats;

    // optional: JSON or structured map of class-specific prices (economy, business, etc.)
    @Column(columnDefinition = "TEXT")
    String fareRules; // could store JSON describing fare classes

    @OneToMany(mappedBy = "flight", cascade = CascadeType.ALL)
    List<Booking> bookings = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "flight_status", nullable = false)
    FlightStatus flightStatus;
    // constructors/getters/setters...
}
