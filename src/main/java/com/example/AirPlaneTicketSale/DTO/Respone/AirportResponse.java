package com.example.AirPlaneTicketSale.DTO.Respone;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AirportResponse {
    Long id;
    String code;
    String name;

    String city;
    String country;

    Double latitude;
    Double longitude;
}
