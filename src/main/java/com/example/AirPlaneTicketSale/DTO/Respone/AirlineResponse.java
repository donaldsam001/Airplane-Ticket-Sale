package com.example.AirPlaneTicketSale.DTO.Respone;

import java.util.List;

import com.example.AirPlaneTicketSale.Entity.Aircraft;
import com.example.AirPlaneTicketSale.Entity.Flight;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AirlineResponse {
    Long id;
    String name;

    // IATA airline code e.g. "TG", unique
    String code;

    String contactEmail;
    String contactPhone;

    List<Aircraft> aircraft;

    List<Flight> flights;
}
