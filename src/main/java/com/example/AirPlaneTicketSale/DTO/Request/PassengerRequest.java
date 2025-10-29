package com.example.AirPlaneTicketSale.DTO.Request;

import java.time.LocalDate;

import com.example.AirPlaneTicketSale.DTO.Enums.PassengerType;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PassengerRequest {
    String firstName;
    String lastName;
    PassengerType passengerType; // ADULT, CHILD, INFANT
    LocalDate dateOfBirth;
    String passportNumber;
    String nationality;
}
