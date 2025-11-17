package com.example.AirPlaneTicketSale.Repository;

import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.CreateFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Request.SearchFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Request.UpdateFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.FlightResponse;

public interface FlightService {
    List<FlightResponse> searchFlights(SearchFlightRequest request);

    FlightResponse createFlight(
            String airlineCode,
            String aircraftCode,
            String departurePort,
            String destinationPort,
            CreateFlightRequest request);

    FlightResponse updateFlight(String id, UpdateFlightRequest request);

    void adjustAvailableSeats(Long flightId, int delta); // transactional
}
