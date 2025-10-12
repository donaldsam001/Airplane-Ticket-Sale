package com.example.AirPlaneTicketSale.DTO.Request;
import com.example.AirPlaneTicketSale.Entity.Aircraft;
import com.example.AirPlaneTicketSale.Entity.Flight;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import lombok.*;

import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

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
