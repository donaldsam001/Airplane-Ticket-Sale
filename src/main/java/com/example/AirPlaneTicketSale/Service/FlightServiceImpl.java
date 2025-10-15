package com.example.AirPlaneTicketSale.Service;

import java.time.LocalDateTime;
import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.CreateFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.FlightResponse;
import com.example.AirPlaneTicketSale.Entity.Aircraft;
import com.example.AirPlaneTicketSale.Entity.Airline;
import com.example.AirPlaneTicketSale.Entity.Airport;
import com.example.AirPlaneTicketSale.Entity.Flight;
import com.example.AirPlaneTicketSale.Mapper.FlightMapper;
import com.example.AirPlaneTicketSale.Repository.*;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Service
@RequiredArgsConstructor
@Slf4j
public class FlightServiceImpl implements FlightService {
    FlightMapper flightMapper;
    FlightRepository flightRepository;

    AirlineRepository airlineRepository;
    AirportRepository airportRepository1;
    AirportRepository airportRepository2;
    AircraftRepository aircraftRepository1;

    @Override
    public List<Flight> searchFlights(String fromCode, String toCode, LocalDateTime from, LocalDateTime to) {
        return null;
    }

    @Override
    public FlightResponse createFlight(CreateFlightRequest request) {
        log.info("Create flight.");
        Airport departure = airportRepository1
                .findByCode(request.getDepartureAirport().getCode())
                .orElseThrow(() -> new RuntimeException("Departure airport not found: "
                        + request.getDepartureAirport().getCode()));

        Airport destination = airportRepository2
                .findByCode(request.getDestinationAirport().getCode())
                .orElseThrow(() -> new RuntimeException("Destination airport not found: "
                        + request.getDestinationAirport().getCode()));

        Aircraft aircraft = aircraftRepository1
                .findByRegistrationNumber(request.getAircraft().getRegistrationNumber())
                .orElseThrow(() -> new RuntimeException(
                        "Aircraft not found: " + request.getAircraft().getRegistrationNumber()));

        Airline airline = airlineRepository
                .findByCode(request.getAirline().getCode())
                .orElseThrow(() -> new RuntimeException(
                        "Airline not found: " + request.getAirline().getCode()));

        Flight flight = flightMapper.toFlight(request);
        flight.setDepartureAirport(departure);
        flight.setDestinationAirport(destination);
        flight.setAirline(airline);
        flight.setAircraft(aircraft);
        flight.setTotalSeats(aircraft.getTotalSeats());
        //        flight.setFareRules(flight.getFareRules()); // keep JSON string as-is

        return flightMapper.toFlightResponse(flightRepository.save(flight));
    }

    @Override
    public Flight updateFlight(Long id, Flight flight) {
        return null;
    }

    @Override
    public void adjustAvailableSeats(Long flightId, int delta) {}
}
