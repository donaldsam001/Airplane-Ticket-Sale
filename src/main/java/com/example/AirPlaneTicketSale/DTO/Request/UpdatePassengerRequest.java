package com.example.AirPlaneTicketSale.DTO.Request;

import com.example.AirPlaneTicketSale.Entity.PassengerType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdatePassengerRequest {
    // passenger personal details (could be used for ticket)
    String firstName;
    String lastName;
    PassengerType passengerType; // ADULT, CHILD, INFANT
    LocalDate dateOfBirth;
    String passportNumber;
    String nationality;
}
