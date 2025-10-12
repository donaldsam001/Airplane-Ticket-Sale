package com.example.AirPlaneTicketSale.Repository;
import com.example.AirPlaneTicketSale.Entity.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.*;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    List<Flight> findByDepartureAirportCodeAndDestinationAirportCodeAndDepartureTimeBetween(
            String departureCode, String destinationCode, LocalDateTime from, LocalDateTime to
    );

    Optional<Flight> findByFlightNumberAndDepartureTime(
            String flightNumber, LocalDateTime departureTime);
}
