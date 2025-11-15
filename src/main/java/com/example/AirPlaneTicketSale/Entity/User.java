package com.example.AirPlaneTicketSale.Entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.example.AirPlaneTicketSale.Validator.PasswordConstraint;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
// @Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    // username/email used for login
    @Column(nullable = false, unique = true)
    String email;

    String username;
    @Column(nullable = false)
    String passwordHash; // store hashed password

    String firstName;
    String lastName;
    String phone;

    //     roles: ADMIN, CUSTOMER
//    @ElementCollection(fetch = FetchType.EAGER)
//    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
//    @Column(name = "role")
    @ManyToMany
    Set<Role> roles;

    LocalDateTime registeredAt;

    Boolean isActive = true;

    @OneToMany(mappedBy = "bookedBy")
    @JsonManagedReference("user-bookings") // parent → list of bookings
    List<Booking> bookings = new ArrayList<>();

    // constructors/getters/setters...
}
