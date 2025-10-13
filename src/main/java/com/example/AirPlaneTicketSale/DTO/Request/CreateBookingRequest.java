package com.example.AirPlaneTicketSale.DTO.Request;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.example.AirPlaneTicketSale.Entity.BookingStatus;
import com.example.AirPlaneTicketSale.Entity.Flight;
import com.example.AirPlaneTicketSale.Entity.PaymentStatus;
import com.example.AirPlaneTicketSale.Entity.User;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateBookingRequest {

    String bookingCode;

    /** The ID of the selected flight */
    Flight flight;

    /** The ID of the user making the booking (from authentication context) */
    User user;


    /** Total expected price (can be validated against system calculation) */
    BigDecimal totalPrice;

    /** List of passengers to include in the booking */
    List<PassengerRequest> passengers;

    /** Optional notes (e.g., seat preference, special meal, wheelchair request) */
    String notes;
}
