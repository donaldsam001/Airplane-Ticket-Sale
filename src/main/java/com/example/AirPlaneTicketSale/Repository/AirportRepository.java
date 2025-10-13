package com.example.AirPlaneTicketSale.Repository;

import java.util.Optional;

import com.example.AirPlaneTicketSale.Entity.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AirportRepository extends JpaRepository<Airport, Long> {
    Optional<Airport> findByCode(String airportCode);
}
