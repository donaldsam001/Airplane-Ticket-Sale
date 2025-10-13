package com.example.AirPlaneTicketSale.Service;

import com.example.AirPlaneTicketSale.DTO.Request.*;
import com.example.AirPlaneTicketSale.DTO.Respone.*;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Mapper.AircraftMapper;
import com.example.AirPlaneTicketSale.Mapper.AirlineMapper;
import com.example.AirPlaneTicketSale.Mapper.AirportMapper;
import com.example.AirPlaneTicketSale.Mapper.FlightMapper;
import com.example.AirPlaneTicketSale.Repository.AircraftRepository;
import com.example.AirPlaneTicketSale.Repository.AirlineRepository;
import com.example.AirPlaneTicketSale.Repository.AirportRepository;
import com.example.AirPlaneTicketSale.Repository.FlightRepository;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Service
@RequiredArgsConstructor
@Slf4j
public class AdminService {
    FlightMapper flightMapper;
    FlightRepository flightRepository;

    AirportMapper airportMapper;
    AirportRepository airportRepository;

    AircraftMapper aircraftMapper;
    AircraftRepository aircraftRepository;

    AirlineMapper airlineMapper;
    AirlineRepository airlineRepository;
    AirlineRepository airlineRepository1;

    AirportRepository airportRepository1;
    AirportRepository airportRepository2;
    AircraftRepository aircraftRepository1;

    //    @Transactional
    //    public FlightResponse createFlight(CreateFlightRequest request) {
    //        log.info("Create flight.");
    //        Airport departure = airportRepository1.findByCode(request.getDepartureAirport().getCode())
    //                .orElseThrow(() -> new RuntimeException("Departure airport not found: " +
    // request.getDepartureAirport().getCode()));
    //
    //        Airport destination = airportRepository2.findByCode(request.getDestinationAirport().getCode())
    //                .orElseThrow(() -> new RuntimeException("Destination airport not found: " +
    // request.getDestinationAirport().getCode()));
    //
    //        Aircraft aircraft =
    // aircraftRepository1.findByRegistrationNumber(request.getAircraft().getRegistrationNumber())
    //                .orElseThrow(()-> new RuntimeException("Aircraft not found: "+
    // request.getAircraft().getRegistrationNumber()));
    //
    //        Airline airline = airlineRepository.findByCode(request.getAirline().getCode())
    //                .orElseThrow(() -> new RuntimeException("Airline not found: " + request.getAirline().getCode()));
    //
    //        Flight flight = flightMapper.toFlight(request);
    //        flight.setDepartureAirport(departure);
    //        flight.setDestinationAirport(destination);
    //        flight.setAirline(airline);
    //        flight.setAircraft(aircraft);
    //        flight.setFareRules(request.getFareRules()); // keep JSON string as-is
    //
    //        return flightMapper.toFlightResponse(flightRepository.save(flight));
    //    }

    @Transactional
    public AircraftResponse createAircraft(CreateAircraftRequest request) {
        log.info("Create aircraft.");

        Airline airline = airlineRepository
                .findByCode(request.getAirline().getCode())
                .orElseThrow(() -> new RuntimeException(
                        "Airline not found: " + request.getAirline().getCode()));

        Aircraft aircraft = aircraftMapper.toAircraft(request);
        //        aircraft.setSeatConfiguration(request.getSeatConfiguration()); // keep as JSON string
        aircraft.setAirline(airline);

        return aircraftMapper.toAircraftResponse(aircraftRepository.save(aircraft));
    }

    public AirlineResponse createAirline(CreateAirlineRequest request) {
        log.info("Create airline.");

        Airline airline = airlineMapper.toAirline(request);

        return airlineMapper.toAirlineResponse(airlineRepository.save(airline));
    }

    public AirportResponse createAirport(CreateAirportRequest request) {
        log.info("Create airport.");

        Airport airport = airportMapper.toAirport(request);

        return airportMapper.toAirportResponse(airportRepository.save(airport));
    }
}
