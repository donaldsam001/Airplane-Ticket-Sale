package com.example.AirPlaneTicketSale.DTO.Respone;

import java.time.LocalDateTime;
import java.util.Set;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE) // ATTRIBUTE DEFAULT IS PRIVATE
public class UserResponse {
    Long id;
    String email;
    //    String passwordHash;
    String firstName;
    String lastName;
    String phone;
    LocalDateTime registeredAt;
    Boolean isActive;
    //    List<Booking> bookings;
    Set<RoleResponse> roles;
}
