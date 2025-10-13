package com.example.AirPlaneTicketSale.Entity;

import java.util.*;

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
@Table(name = "airlines")
public class Airline {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    // IATA airline code e.g. "TG", unique
    @Column(length = 10, unique = true)
    private String code;

    private String contactEmail;
    private String contactPhone;

    @OneToMany(mappedBy = "airline")
    @JsonManagedReference("airline-aircraft") // parent → list of aircraft
    private List<Aircraft> aircraft = new ArrayList<>();

    @OneToMany(mappedBy = "airline")
    @JsonManagedReference("airline-flights") // parent → list of flights
    private List<Flight> flights = new ArrayList<>();

    // constructors/getters/setters...
}
