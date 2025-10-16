package com.example.AirPlaneTicketSale.Repository;

import java.time.LocalDateTime;
import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.CreateFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.FlightResponse;
import com.example.AirPlaneTicketSale.Entity.Flight;

public interface FlightService {
    List<Flight> searchFlights(String fromCode, String toCode, LocalDateTime from, LocalDateTime to);

    FlightResponse createFlight(String airlineCode, String aircraftCode,String departurePort, String destinationPort, CreateFlightRequest request);

    Flight updateFlight(Long id, Flight flight);

    void adjustAvailableSeats(Long flightId, int delta); // transactional
}
