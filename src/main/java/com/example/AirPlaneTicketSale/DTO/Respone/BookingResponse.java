package com.example.AirPlaneTicketSale.DTO.Respone;

import java.math.BigDecimal;
import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Enums.SeatType;
import com.example.AirPlaneTicketSale.DTO.Request.PassengerRequest;
import com.example.AirPlaneTicketSale.Entity.Flight;
import com.example.AirPlaneTicketSale.Entity.User;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE) // ATTRIBUTE DEFAULT IS PRIVATE
public class BookingResponse {
    String bookingCode;

    /** The ID of the selected flight */
    Flight flight;

    /** The ID of the user making the booking (from authentication context) */
    User user;

    SeatType seatType;
    /** Total expected price (can be validated against system calculation) */
    BigDecimal totalPrice;

    /** List of passengers to include in the booking */
//    List<PassengerRequest> passengers;

    /** Optional notes (e.g., seat preference, special meal, wheelchair request) */
    String notes;
}
