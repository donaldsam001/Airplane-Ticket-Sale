package com.example.AirPlaneTicketSale.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.AirPlaneTicketSale.DTO.Enums.PaymentMethod;
import com.example.AirPlaneTicketSale.DTO.Enums.PaymentStatus;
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
        name = "payments",
        indexes = {@Index(columnList = "transactionRef")})
@Getter
@Setter
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // reference from payment gateway
    @Column(nullable = false, unique = true)
    private String transactionRef;

    @ManyToOne(optional = false)
    @JoinColumn(name = "booking_id")
    @JsonBackReference("bookings-payments") // child → parent
    private Booking booking;

    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod; // CREDIT_CARD, PAYPAL, BANK_TRANSFER, WALLET etc.

    @Enumerated(EnumType.STRING)
    private PaymentStatus status; // PENDING, COMPLETED, FAILED, REFUNDED

    private LocalDateTime paidAt;

    private String gatewayResponse; // optional raw response or message

    // constructors/getters/setters...
}
