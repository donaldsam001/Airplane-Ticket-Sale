package com.example.AirPlaneTicketSale.DTO.Respone;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import com.example.AirPlaneTicketSale.Entity.Booking;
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
    String passwordHash;
    String firstName;
    String lastName;
    String phone;
    Set<String> roles;
    LocalDateTime registeredAt;
    Boolean isActive;
    List<Booking> bookings;
}
