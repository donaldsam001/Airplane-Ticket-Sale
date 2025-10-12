package com.example.AirPlaneTicketSale.DTO.Request;

import com.example.AirPlaneTicketSale.Entity.PassengerType;
import lombok.*;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
public class PassengerRequest {
    private String firstName;
    private String lastName;
    private PassengerType passengerType; // ADULT, CHILD, INFANT
    private LocalDate dateOfBirth;
    private String passportNumber;
    private String nationality;
}
