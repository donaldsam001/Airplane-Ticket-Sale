package com.example.AirPlaneTicketSale.DTO.Request;

import com.example.AirPlaneTicketSale.Validator.PasswordConstraint;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE) // ATTRIBUTE DEFAULT IS PRIVATE
public class UserRegistrationRequest {
    String email;

    @PasswordConstraint(message = "PASSWORD_INVALID")
    String passwordHash;

    @Pattern(regexp = "^[A-Za-z]+$", message = "First name must contain only letters")
    String firstName;

    @Pattern(regexp = "^[A-Za-z]+$", message = "Last name must contain only letters")
    String lastName;

    @Size(min = 9, max = 11, message = "INVALID_PHONE")
    String phone;
    //    Set<String> roles;
    //    LocalDateTime registeredAt;
    //    Boolean isActive;
    //    List<Booking> bookings;
}
