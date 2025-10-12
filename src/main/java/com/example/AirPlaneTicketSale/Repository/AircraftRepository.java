package com.example.AirPlaneTicketSale.Repository;

import com.example.AirPlaneTicketSale.Entity.Aircraft;
import com.example.AirPlaneTicketSale.Entity.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AircraftRepository extends JpaRepository<Aircraft, Long> {
    Optional<Aircraft> findByRegistrationNumber(String registrationNumber);
}
