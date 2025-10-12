package com.example.AirPlaneTicketSale.DTO.Request;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateBookingRequest {
    /** The ID of the selected flight */
    private Long flightId;

    /** The ID of the user making the booking (from authentication context) */
    private Long userId;

    /** List of passengers to include in the booking */
    private List<PassengerRequest> passengers;

    /** Total expected price (can be validated against system calculation) */
    private BigDecimal totalPrice;

    /** Optional notes (e.g., seat preference, special meal, wheelchair request) */
    private String notes;
}
