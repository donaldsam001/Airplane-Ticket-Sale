package com.example.AirPlaneTicketSale.DTO.Request;
import com.example.AirPlaneTicketSale.Entity.Airline;
import com.example.AirPlaneTicketSale.Entity.Flight;
import lombok.*;

import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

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
    Airline airline;
//    List<Flight> flights;
}
