package com.example.AirPlaneTicketSale.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.CreateFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Request.SearchFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Request.UpdateFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.FlightResponse;
import com.example.AirPlaneTicketSale.Entity.Aircraft;
import com.example.AirPlaneTicketSale.Entity.Airline;
import com.example.AirPlaneTicketSale.Entity.Airport;
import com.example.AirPlaneTicketSale.Entity.Flight;
import com.example.AirPlaneTicketSale.Exception.AppException;
import com.example.AirPlaneTicketSale.Exception.ErrorCode;
import com.example.AirPlaneTicketSale.Mapper.FlightMapper;
import com.example.AirPlaneTicketSale.Repository.*;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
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
    @PreAuthorize("hasAuthority('FLIGHT_VIEW')")
    public List<FlightResponse> searchFlights(SearchFlightRequest request) {
        if (request.getFromAirportCode() == null || request.getToAirportCode() == null) {
            throw new AppException(ErrorCode.UNCATEGORIZED_EXCEPTION);
        }

        LocalDateTime start = request.getDepartFrom() != null
                ? request.getDepartFrom()
                : LocalDateTime.now();

        LocalDateTime end = request.getDepartTo() != null
                ? request.getDepartTo()
                : start.plusDays(1);   // default: 24h range

        List<Flight> flights = flightRepository.searchFlights(
                request.getFromAirportCode(),
                request.getToAirportCode(),
                start,
                end
        );

        return flights.stream()
                .map(flightMapper::toFlightResponse)
                .toList();
    }

    @Override
    @PreAuthorize("hasAuthority('FLIGHT_EDIT')")
    public FlightResponse createFlight(String airlineCode, String aircraftCode,String departurePort, String destinationPort, CreateFlightRequest request) {
        log.info("Create flight.");
        Airport departure = airportRepository1
                .findByCode(departurePort)
                .orElseThrow(() -> new AppException(ErrorCode.AIRPORT_NOT_FOUND));

        Airport destination = airportRepository2
                .findByCode(destinationPort)
                .orElseThrow(() -> new AppException(ErrorCode.AIRPORT_NOT_FOUND));

        Aircraft aircraft = aircraftRepository1
                .findByRegistrationNumber(aircraftCode)
                .orElseThrow(() -> new AppException(ErrorCode.AIRCRAFT_NOT_FOUND));

        Airline airline = airlineRepository
                .findByCode(airlineCode)
                .orElseThrow(() -> new AppException(ErrorCode.AIRLINE_NOT_FOUND));

        if(request.getAvailableSeats()> aircraft.getTotalSeats() || request.getAvailableSeats() <= 0){
            log.info("Invalid seat.");
            throw new AppException(ErrorCode.INVALID_AVAILABLE_SEATS);
        }

        if(request.getBasePrice() == null || request.getBasePrice().compareTo(BigDecimal.ZERO) <= 0){
            throw new AppException(ErrorCode.INVALID_PRICE);
        }

        if(flightRepository.findByFlightNumber(request.getFlightNumber()).isPresent()){
            throw new AppException(ErrorCode.FLIGHT_EXISTED);
        }

        Flight flight = flightMapper.toFlight(request);
        flight.setDepartureAirport(departure);
        flight.setDestinationAirport(destination);
        flight.setAirline(airline);
        flight.setAircraft(aircraft);
        flight.setTotalSeats(aircraft.getTotalSeats());

        return flightMapper.toFlightResponse(flightRepository.save(flight));
    }

    @Override
    @PreAuthorize("hasAuthority('FLIGHT_EDIT')")
    public FlightResponse updateFlight (String code, UpdateFlightRequest request){
        Flight flight = flightRepository.findByFlightNumber(code)
                .orElseThrow(()-> new AppException(ErrorCode.FLIGHT_NOT_FOUND));

        flightMapper.updateFlight(flight, request);

        return flightMapper.toFlightResponse( flightRepository.save(flight));
    }

    @PreAuthorize("hasAuthority('FLIGHT_VIEW')")
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    @Override
    public void adjustAvailableSeats(Long flightId, int delta) {}
}
