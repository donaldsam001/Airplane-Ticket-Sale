package com.example.AirPlaneTicketSale.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.AirPlaneTicketSale.DTO.Enums.SeatType;
import com.example.AirPlaneTicketSale.DTO.Enums.TicketStatus;
import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    // unique ticket code e.g. 13-digit or UUID
    @Column(nullable = false, unique = true)
    String ticketNumber;

    @ManyToOne(optional = false)
    @JoinColumn(name = "booking_id")
    Booking booking;

    @ManyToOne(optional = false)
    @JoinColumn(name = "flight_id")
    Flight flight;

    @Enumerated(EnumType.STRING)
    SeatType seatType;

    @ManyToOne(optional = false)
    @JoinColumn(name = "passenger_id")
    Passenger passenger;

    // seat assigned (e.g., "12A"). For no-seat bookings this can be null
    String seatNumber;

    // fare paid for this ticket
    @Column(precision = 10, scale = 2, nullable = false)
    BigDecimal price;

    @Enumerated(EnumType.STRING)
    TicketStatus status; // ISSUED, CANCELLED, REFUNDED, USED

    LocalDateTime issuedAt;

    // constructors/getters/setters...
}
