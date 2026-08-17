package com.example.AirPlaneTicketSale.Repository;

import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.CreateFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Request.RoundTripSearchFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Request.SearchFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Request.UpdateFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.FlightResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.RoundTripFlightResponse;

public interface FlightService {
    List<FlightResponse> searchFlights(SearchFlightRequest request);

    RoundTripFlightResponse searchRoundTripFlights(RoundTripSearchFlightRequest request);

    FlightResponse createFlight(
            String airlineCode,
            String aircraftCode,
            String departurePort,
            String destinationPort,
            CreateFlightRequest request);

    FlightResponse updateFlight(String id, UpdateFlightRequest request);
}
