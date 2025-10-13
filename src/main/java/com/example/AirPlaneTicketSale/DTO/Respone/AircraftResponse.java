package com.example.AirPlaneTicketSale.DTO.Respone;

import java.util.List;

import com.example.AirPlaneTicketSale.Entity.Airline;
import com.example.AirPlaneTicketSale.Entity.Flight;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AircraftResponse {
    Long id;
    String model;
    String registrationNumber;
    Integer totalSeats;
    String seatConfiguration;
    Airline airline;
    List<Flight> flights;
}
