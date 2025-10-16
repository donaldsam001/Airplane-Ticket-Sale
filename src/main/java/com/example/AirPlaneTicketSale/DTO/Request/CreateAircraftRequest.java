package com.example.AirPlaneTicketSale.DTO.Request;

import com.example.AirPlaneTicketSale.Entity.Airline;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateAircraftRequest {
    String model;
    String registrationNumber;
    Integer totalSeats;
    String seatConfiguration;
//    Airline airline;
    //    List<Flight> flights;
}
