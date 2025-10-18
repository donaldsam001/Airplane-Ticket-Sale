package com.example.AirPlaneTicketSale.Service;

import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.*;
import com.example.AirPlaneTicketSale.DTO.Respone.*;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Mapper.AircraftMapper;
import com.example.AirPlaneTicketSale.Mapper.AirlineMapper;
import com.example.AirPlaneTicketSale.Mapper.AirportMapper;
import com.example.AirPlaneTicketSale.Mapper.FlightMapper;
import com.example.AirPlaneTicketSale.Repository.*;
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
    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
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
    UserRepository userRepository;

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public List<Airport> getAirports() {
        return airportRepository.findAll();
    }

    public List<Airline> getAirlines() {
        return airlineRepository.findAll();
    }

    public List<Aircraft> getAircrafts() {
        return aircraftRepository.findAll();
    }

    public List<Flight> getFlights() {
        return flightRepository.findAll();
    }

    public List<Booking> getBookings() {
        return bookingRepository.findAll();
    }

    public List<Payment> getPayments() {
        return paymentRepository.findAll();
    }

    public List<Booking> getBookings(String airlineCode, String aircraftCode, String airportCode, String flightNumber) {
        log.info("Fetching bookings with airlineCode={}, aircraftCode={}, airportCode={}, flightNumber={}",
                airlineCode, aircraftCode, airportCode, flightNumber);

        try {
            List<Booking> bookings = bookingRepository.findByFilters(airlineCode, aircraftCode, airportCode, flightNumber);
            log.info("Found {} bookings", bookings.size());
            return bookings;
        } catch (Exception e) {
            log.error("Error fetching bookings: {}", e.getMessage(), e);
            throw new RuntimeException("Unable to fetch bookings", e);
        }
    }

    @Transactional
    public AircraftResponse createAircraft(String airlineCode, CreateAircraftRequest request) {
        log.info("Create aircraft.");

        Airline airline = airlineRepository
                .findByCode(airlineCode)
                .orElseThrow(() -> new RuntimeException(
                        "Airline not found: " + airlineCode));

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
