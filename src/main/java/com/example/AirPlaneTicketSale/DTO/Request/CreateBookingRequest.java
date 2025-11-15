package com.example.AirPlaneTicketSale.DTO.Request;

import java.math.BigDecimal;
import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Enums.SeatType;
import com.example.AirPlaneTicketSale.Entity.Flight;
import com.example.AirPlaneTicketSale.Entity.User;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateBookingRequest {
    /** The ID of the user making the booking (from authentication context) */
    User user;

    SeatType seatType;
    /** List of passengers to include in the booking */
    List<PassengerRequest> passengers;

    /** Optional notes (e.g., seat preference, special meal, wheelchair request) */
    String notes;
}
