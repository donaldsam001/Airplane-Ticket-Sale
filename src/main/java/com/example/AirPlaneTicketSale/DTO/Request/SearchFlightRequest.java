package com.example.AirPlaneTicketSale.DTO.Request;

import java.time.LocalDateTime;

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

    LocalDateTime departFrom; // start filter
    LocalDateTime departTo; // end filter
}
