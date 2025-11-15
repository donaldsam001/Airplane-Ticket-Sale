package com.example.AirPlaneTicketSale.DTO.Respone;

import java.util.Set;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE) // ATTRIBUTE DEFAULT IS PRIVATE
public class RoleResponse {
    String name;
    String description;

    Set<PermissionResponse> permissions;
}
