package com.example.AirPlaneTicketSale.DTO.Respone;

import java.util.List;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoundTripFlightResponse {
    List<FlightResponse> outboundFlights;
    List<FlightResponse> returnFlights;
}
