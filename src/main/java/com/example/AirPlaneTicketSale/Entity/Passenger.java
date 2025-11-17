package com.example.AirPlaneTicketSale.Entity;

import java.time.LocalDate;
import java.util.*;

import com.example.AirPlaneTicketSale.DTO.Enums.PassengerType;
import com.fasterxml.jackson.annotation.JsonBackReference;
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
@Table(name = "passengers")
public class Passenger {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // passenger personal details (could be used for ticket)
    private String firstName;
    private String lastName;

    @Enumerated(EnumType.STRING)
    private PassengerType passengerType; // ADULT, CHILD, INFANT

    private LocalDate dateOfBirth;

    @Column(nullable = false, unique = true)
    private String passportNumber;

    private String nationality;

    @ManyToOne()
    @JoinColumn(name = "booking_id")
    @JsonBackReference("bookings-passengers") // child → parent
    private Booking booking;

    // each passenger may have a ticket (one-to-one from passenger -> ticket) or multiple tickets if multiple segments
    @OneToMany(mappedBy = "passenger", cascade = CascadeType.ALL)
    private List<Ticket> tickets = new ArrayList<>();

    // constructors/getters/setters...
}
