package com.example.AirPlaneTicketSale.Repository;

import com.example.AirPlaneTicketSale.Entity.Flight;

import java.time.LocalDateTime;
import java.util.List;

public interface FlightService {
    List<Flight> searchFlights(String fromCode, String toCode, LocalDateTime from, LocalDateTime to);
    Flight createFlight(Flight flight);
    Flight updateFlight(Long id, Flight flight);
    void adjustAvailableSeats(Long flightId, int delta); // transactional
}
