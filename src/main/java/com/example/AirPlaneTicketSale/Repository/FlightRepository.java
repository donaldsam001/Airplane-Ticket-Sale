package com.example.AirPlaneTicketSale.Repository;

import java.time.LocalDateTime;
import java.util.*;

import com.example.AirPlaneTicketSale.Entity.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

    @Query("""
    SELECT f FROM Flight f
    WHERE f.departureAirport.code = :from
      AND f.destinationAirport.code = :to
      AND f.departureTime BETWEEN :startTime AND :endTime
      AND f.availableSeats > 0
    ORDER BY f.departureTime ASC
""")
    List<Flight> searchFlights(
            @Param("from") String from,
            @Param("to") String to,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );

    Optional<Flight> findByFlightNumber(String flightNumber);

    Optional<Flight> findByFlightNumberAndDepartureTime(String flightNumber, LocalDateTime departureTime);
}
