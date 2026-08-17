package com.example.AirPlaneTicketSale.DTO.Request;

import java.time.LocalDate;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoundTripSearchFlightRequest {
    String fromAirportCode;
    String toAirportCode;

    LocalDate startDate;
    LocalDate endDate;
}
