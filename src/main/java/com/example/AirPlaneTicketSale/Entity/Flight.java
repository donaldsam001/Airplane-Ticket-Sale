package com.example.AirPlaneTicketSale.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;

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
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Business flight number (e.g., TG102)
    @Column(nullable = false, unique = true)
    private String flightNumber;

    @ManyToOne(optional = false)
    @JoinColumn(name = "departure_airport_id")
    private Airport departureAirport;

    @ManyToOne(optional = false)
    @JoinColumn(name = "destination_airport_id")
    private Airport destinationAirport;

    @Column(nullable = false)
    private LocalDateTime departureTime;

    @Column(nullable = false)
    private LocalDateTime arrivalTime;

    @ManyToOne
    @JoinColumn(name = "airline_id")
    @JsonBackReference("airline-flights") // child → parent
    private Airline airline;

    @ManyToOne
    @JoinColumn(name = "aircraft_id")
    @JsonBackReference("aircraft-flights") // child → parent
    private Aircraft aircraft;

    // standard base price for an adult in the default class; use pricing rules in services for class/discounts
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal basePrice;

    // total seats (from aircraft ideally) and available seats
    private Integer totalSeats;
    private Integer availableSeats;

    // optional: JSON or structured map of class-specific prices (economy, business, etc.)
    @Column(columnDefinition = "TEXT")
    private String fareRules; // could store JSON describing fare classes

    @OneToMany(mappedBy = "flight", cascade = CascadeType.ALL)
    private List<Booking> bookings = new ArrayList<>();

    @OneToMany(mappedBy = "flight", cascade = CascadeType.ALL)
    private List<Ticket> tickets = new ArrayList<>();

    // constructors/getters/setters...
}
