package com.example.AirPlaneTicketSale.DTO.Respone;
import com.example.AirPlaneTicketSale.Entity.Airline;
import com.example.AirPlaneTicketSale.Entity.Flight;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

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