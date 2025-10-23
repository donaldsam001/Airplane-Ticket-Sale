package com.example.AirPlaneTicketSale.DTO.Request;

import com.example.AirPlaneTicketSale.Entity.BookingStatus;
import com.example.AirPlaneTicketSale.Entity.PaymentStatus;
import com.example.AirPlaneTicketSale.Entity.User;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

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
