package com.example.AirPlaneTicketSale.Repository;

import java.util.Optional;

import com.example.AirPlaneTicketSale.Entity.Airline;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AirlineRepository extends JpaRepository<Airline, Long> {
    Optional<Airline> findByCode(String airlineCode);
}
