package com.example.AirPlaneTicketSale.DTO.Request;
import jakarta.persistence.Column;
import lombok.*;

import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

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
