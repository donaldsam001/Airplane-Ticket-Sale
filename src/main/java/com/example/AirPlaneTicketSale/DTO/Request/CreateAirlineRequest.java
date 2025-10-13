package com.example.AirPlaneTicketSale.DTO.Request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateAirlineRequest {
    String name;

    // IATA airline code e.g. "TG", unique
    String code;

    String contactEmail;
    String contactPhone;

    //    List<Aircraft> aircraft;
    //
    //    List<Flight> flights;
}
