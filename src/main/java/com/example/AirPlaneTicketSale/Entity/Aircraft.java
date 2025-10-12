package com.example.AirPlaneTicketSale.Entity;
import java.util.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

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
    private String registrationNumber;

    // total seats capacity
    private Integer totalSeats;

    // optional: seat configuration json/xml or reference to Seat entities if modeled
    @Column(columnDefinition = "TEXT")
    private String seatConfiguration;

    @ManyToOne
    @JoinColumn(name = "airline_id")
    private Airline airline;

    @OneToMany(mappedBy = "aircraft")
    private List<Flight> flights = new ArrayList<>();

    // constructors/getters/setters...
}
