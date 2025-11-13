package com.example.AirPlaneTicketSale.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

import com.example.AirPlaneTicketSale.DTO.Enums.BookingStatus;
import com.example.AirPlaneTicketSale.DTO.Enums.PaymentStatus;
import com.example.AirPlaneTicketSale.DTO.Enums.SeatType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "bookings",
        indexes = {@Index(columnList = "bookingCode"), @Index(columnList = "createdAt")})
@Getter
@Setter
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // human-friendly reservation / PNR code
    @Column(length = 64, nullable = false, unique = true)
    private String bookingCode;

    @ManyToOne(optional = false)
    @JoinColumn(name = "flight_id")
    @JsonBackReference("flights-bookings") // child → parent
    private Flight flight;

    // user who made the booking (nullable if guest booking supported, but recommended to require registration)
    @ManyToOne
    @JoinColumn(name = "booked_by_user_id")
    @JsonBackReference("user-bookings") // child → parent
    private User bookedBy;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus paymentStatus;

    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatType seatType;

    @JsonManagedReference("bookings-passengers") // parent → list of passengers
    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Passenger> passengers = new ArrayList<>();
    //
    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ticket> tickets = new ArrayList<>();
    //
    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL)
    @JsonManagedReference("bookings-payments") // parent → list of payments
    private List<Payment> payments = new ArrayList<>();

    private String notes;

    // constructors/getters/setters...
    public void addPassenger(Passenger p) {
        passengers.add(p);
        p.setBooking(this);
    }

    public void removePassenger(Passenger p) {
        passengers.remove(p);
        p.setBooking(null);
    }
}
