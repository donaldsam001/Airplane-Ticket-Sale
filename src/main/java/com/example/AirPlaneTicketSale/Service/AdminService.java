package com.example.AirPlaneTicketSale.Service;

import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.*;
import com.example.AirPlaneTicketSale.DTO.Respone.*;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Exception.AppException;
import com.example.AirPlaneTicketSale.Exception.ErrorCode;
import com.example.AirPlaneTicketSale.Mapper.*;
import com.example.AirPlaneTicketSale.Repository.*;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Service
@RequiredArgsConstructor
@Slf4j
public class AdminService {
    AirportMapper airportMapper;
    AirportRepository airportRepository;

    AircraftMapper aircraftMapper;
    AircraftRepository aircraftRepository;

    AirlineMapper airlineMapper;
    AirlineRepository airlineRepository;
    UserRepository userRepository;

    // @PreAuthorize("hasAuthority('CONFIG_EDIT')")
    public List<Airport> getAirports() {
        return airportRepository.findAll();
    }

    // @PreAuthorize("hasAuthority('CONFIG_EDIT')")
    public List<Airline> getAirlines() {
        return airlineRepository.findAll();
    }

    // @PreAuthorize("hasAuthority('CONFIG_EDIT')")
    public List<Aircraft> getAircrafts() {
        return aircraftRepository.findAll();
    }

    @Transactional
    @PreAuthorize("hasAuthority('CONFIG_EDIT')")
    public AircraftResponse createAircraft(String airlineCode, CreateAircraftRequest request) {
        log.info("Create aircraft.");

        Airline airline = airlineRepository
                .findByCode(airlineCode)
                .orElseThrow(() -> new AppException(ErrorCode.AIRLINE_NOT_FOUND));

        String registrationNumber = request.getRegistrationNumber();
        if (aircraftRepository.findByRegistrationNumber(registrationNumber).isPresent()) {
            throw new AppException(ErrorCode.AIRCRAFT_EXISTED);
        }
        if (request.getTotalSeats() <= 0) {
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

    @PreAuthorize("hasAuthority('CONFIG_EDIT')")
    public AirlineResponse createAirline(CreateAirlineRequest request) {
        log.info("Create airline.");
        if (airlineRepository.findByCode(request.getCode()).isPresent()) {
            throw new AppException(ErrorCode.AIRLINE_EXISTED);
        }

        Airline airline = airlineMapper.toAirline(request);

        return airlineMapper.toAirlineResponse(airlineRepository.save(airline));
    }

    @PreAuthorize("hasAuthority('CONFIG_EDIT')")
    public AirportResponse createAirport(CreateAirportRequest request) {
        log.info("Create airport.");
        if (airportRepository.findByCode(request.getCode()).isPresent()) {
            throw new AppException(ErrorCode.AIRPORT_EXISTED);
        }
        Airport airport = airportMapper.toAirport(request);

        return airportMapper.toAirportResponse(airportRepository.save(airport));
    }

    @PreAuthorize("hasAuthority('CONFIG_EDIT')")
    public AirlineResponse updateAirline(String code, UpdateAirlineRequest request) {
        Airline airline =
                airlineRepository.findByCode(code).orElseThrow(() -> new AppException(ErrorCode.AIRLINE_NOT_FOUND));

        airlineMapper.updateAirline(airline, request);

        return airlineMapper.toAirlineResponse(airlineRepository.save(airline));
    }

    @PreAuthorize("hasAuthority('CONFIG_EDIT')")
    public AircraftResponse updateAircraft(String registrationNumber, UpdateAircraftRequest request) {
        Aircraft aircraft = aircraftRepository
                .findByRegistrationNumber(registrationNumber)
                .orElseThrow(() -> new AppException(ErrorCode.AIRCRAFT_NOT_FOUND));

        aircraftMapper.updateAircraft(aircraft, request);

        return aircraftMapper.toAircraftResponse(aircraftRepository.save(aircraft));
    }

    @PreAuthorize("hasAuthority('CONFIG_EDIT')")
    public AirportResponse updateAirport(String code, UpdateAirportRequest request) {
        Airport airport =
                airportRepository.findByCode(code).orElseThrow(() -> new AppException(ErrorCode.AIRPORT_NOT_FOUND));

        airportMapper.updateAirport(airport, request);

        return airportMapper.toAirportResponse(airportRepository.save(airport));
    }
}
