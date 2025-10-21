package com.example.AirPlaneTicketSale.Repository;

import java.time.LocalDateTime;
import java.util.*;

import com.example.AirPlaneTicketSale.Entity.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    List<Flight> findByDepartureAirportCodeAndDestinationAirportCodeAndDepartureTimeBetween(
            String departureCode, String destinationCode, LocalDateTime from, LocalDateTime to);

    Optional<Flight> findByFlightNumber(String flightNumber);

    Optional<Flight> findByFlightNumberAndDepartureTime(String flightNumber, LocalDateTime departureTime);
}
