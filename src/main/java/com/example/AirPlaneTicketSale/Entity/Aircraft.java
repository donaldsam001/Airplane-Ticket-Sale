package com.example.AirPlaneTicketSale.Entity;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "aircrafts")
public class Aircraft {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Manufacturer/model e.g. "Boeing 737-800"
    @Column(nullable = false)
    private String model;

    // Unique tail number if tracked
    @Column(nullable = false, unique = true)
    private String registrationNumber;

    // total seats capacity
    private Integer totalSeats;

    // optional: seat configuration json/xml or reference to Seat entities if modeled
    @Column(columnDefinition = "TEXT")
    private String seatConfiguration;

    @ManyToOne
    @JoinColumn(name = "airline_id")
    @JsonBackReference("airline-aircraft") // child → parent
    private Airline airline;

    @OneToMany(mappedBy = "aircraft")
    @JsonManagedReference("aircraft-flights") // parent → list of children
    private List<Flight> flights = new ArrayList<>();

    // constructors/getters/setters...
}
