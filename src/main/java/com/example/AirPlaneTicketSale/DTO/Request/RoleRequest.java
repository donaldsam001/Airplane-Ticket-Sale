package com.example.AirPlaneTicketSale.DTO.Request;


import java.util.Set;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE) // ATTRIBUTE DEFAULT IS PRIVATE
public class RoleRequest {
    String name;
    String description;
    Set<String> permissions;
}
