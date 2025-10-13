package com.example.AirPlaneTicketSale.Repository;

import java.util.Optional;

import com.example.AirPlaneTicketSale.Entity.Aircraft;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AircraftRepository extends JpaRepository<Aircraft, Long> {
    Optional<Aircraft> findByRegistrationNumber(String registrationNumber);
}
