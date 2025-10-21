package com.example.AirPlaneTicketSale.Service;

import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.*;
import com.example.AirPlaneTicketSale.DTO.Respone.*;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Exception.AppException;
import com.example.AirPlaneTicketSale.Exception.ErrorCode;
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
import org.springframework.dao.DataIntegrityViolationException;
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
                .orElseThrow(() -> new AppException(ErrorCode.AIRLINE_NOT_FOUND));

        String registrationNumber = request.getRegistrationNumber();
        if(aircraftRepository.findByRegistrationNumber(registrationNumber).isPresent()){
            throw new AppException(ErrorCode.AIRCRAFT_EXISTED);
        }
        if(request.getTotalSeats()<=0){
            throw new AppException(ErrorCode.INVALID_TOTAL_SEATS);
        }

        Aircraft aircraft = aircraftMapper.toAircraft(request);
        aircraft.setAirline(airline);

        try {
            Aircraft savedAircraft = aircraftRepository.save(aircraft);
            return aircraftMapper.toAircraftResponse(savedAircraft);
        } catch (DataIntegrityViolationException e) {
            // 5️⃣ Catch DB constraint violations (e.g., unique key duplicate)
            log.error("Aircraft with registration number {} already exists", registrationNumber, e);
            throw new AppException(ErrorCode.AIRCRAFT_EXISTED);
        } catch (Exception e) {
            log.error("Unexpected error creating aircraft", e);
            throw new RuntimeException(e);
        }
    }

    public AirlineResponse createAirline(CreateAirlineRequest request) {
        log.info("Create airline.");
        if(airlineRepository.findByCode(request.getCode()).isPresent()){
            throw new AppException(ErrorCode.AIRLINE_EXISTED);
        }

        Airline airline = airlineMapper.toAirline(request);

        return airlineMapper.toAirlineResponse(airlineRepository.save(airline));
    }

    public AirportResponse createAirport(CreateAirportRequest request) {
        log.info("Create airport.");
        if(airportRepository.findByCode(request.getCode()).isPresent()){
            throw new AppException(ErrorCode.AIRPORT_EXISTED);
        }
        Airport airport = airportMapper.toAirport(request);

        return airportMapper.toAirportResponse(airportRepository.save(airport));
    }
}
