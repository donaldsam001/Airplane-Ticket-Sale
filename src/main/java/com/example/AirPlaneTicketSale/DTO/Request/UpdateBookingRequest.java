package com.example.AirPlaneTicketSale.DTO.Request;

import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Enums.BookingStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateBookingRequest {
    BookingStatus status;
    //    PaymentStatus paymentStatus;
    /** List of passengers to include in the booking */
    List<PassengerRequest> passengers;
    /** Optional notes (e.g., seat preference, special meal, wheelchair request) */
    String notes;
}
