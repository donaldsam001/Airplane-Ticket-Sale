package com.example.AirPlaneTicketSale.DTO.Request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE) // ATTRIBUTE DEFAULT IS PRIVATE
public class UpdateFlightRequest {
    LocalDateTime departureTime;
    LocalDateTime arrivalTime;
    BigDecimal basePrice;
    Integer availableSeats;
    String fareRules; // could store JSON describing fare classes
}
