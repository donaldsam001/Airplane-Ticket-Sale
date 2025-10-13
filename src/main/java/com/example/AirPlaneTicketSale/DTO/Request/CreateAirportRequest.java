package com.example.AirPlaneTicketSale.DTO.Request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateAirportRequest {
    String code;
    String name;

    String city;
    String country;

    Double latitude;
    Double longitude;
}
