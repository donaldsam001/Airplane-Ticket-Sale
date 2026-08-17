package com.example.AirPlaneTicketSale.DTO.Request;

import java.time.LocalDate;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SearchFlightRequest {
    String fromAirportCode;
    String toAirportCode;

    LocalDate departFrom; // inclusive start date filter
    LocalDate departTo; // inclusive end date filter
}
