package com.example.AirPlaneTicketSale.Controller;

import java.util.List;
import java.util.Optional;

import com.example.AirPlaneTicketSale.DTO.Request.*;
import com.example.AirPlaneTicketSale.DTO.Respone.*;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Service.*;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/admin")
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AdminController {
    AdminService adminService;
    FlightServiceImpl flightService;
    BookingServiceImpl bookingService;
    PaymentServiceImpl paymentService;
    UserServiceImpl userService;

    @PostMapping("{airlineCode}/{aircraftCode}/{departureCode}/{destinationCode}/flights")
    APIResponse<FlightResponse> createFlight(
            @PathVariable String airlineCode,
            @PathVariable String aircraftCode,
            @PathVariable String departureCode,
            @PathVariable String destinationCode,
            @RequestBody @Valid CreateFlightRequest request) {
        APIResponse<FlightResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(
                flightService.createFlight(airlineCode, aircraftCode, departureCode, destinationCode, request));
        return apiResponse;
    }

    @PostMapping("/airports")
    APIResponse<AirportResponse> createAirport(@RequestBody @Valid CreateAirportRequest request) {
        APIResponse<AirportResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.createAirport(request));
        return apiResponse;
    }

    @PostMapping("/{airlineCode}/aircrafts")
    APIResponse<AircraftResponse> createAircraft(
            @PathVariable String airlineCode, @RequestBody @Valid CreateAircraftRequest request) {
        APIResponse<AircraftResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.createAircraft(airlineCode, request));
        return apiResponse;
    }

    @PostMapping("/airlines")
    APIResponse<AirlineResponse> createAirline(@RequestBody @Valid CreateAirlineRequest request) {
        APIResponse<AirlineResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.createAirline(request));
        return apiResponse;
    }

    @PutMapping("/airlines/{code}")
    APIResponse<AirlineResponse> updateAirline(@PathVariable String code, @RequestBody UpdateAirlineRequest request) {
        APIResponse<AirlineResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.updateAirline(code, request));
        return apiResponse;
    }

    @PutMapping("/airports/{code}")
    APIResponse<AirportResponse> updateAirport(@PathVariable String code, @RequestBody UpdateAirportRequest request) {
        APIResponse<AirportResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.updateAirport(code, request));
        return apiResponse;
    }

    @PutMapping("/aircrafts/{code}")
    APIResponse<AircraftResponse> updateAircraft(
            @PathVariable String code, @RequestBody UpdateAircraftRequest request) {
        APIResponse<AircraftResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.updateAircraft(code, request));
        return apiResponse;
    }

    @PutMapping("/flights/{code}")
    APIResponse<FlightResponse> updateFlight(@PathVariable String code, @RequestBody UpdateFlightRequest request) {
        APIResponse<FlightResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(flightService.updateFlight(code, request));
        return apiResponse;
    }

    // GET LIST AIRPORT(FULL AIRPORT)
    @GetMapping("/airports")
    APIResponse<List<Airport>> getAirports() {
        return APIResponse.<List<Airport>>builder()
                .result(adminService.getAirports())
                .build();
    }

    // GET LIST AIRLINE(FULL AIRPORT)
    @GetMapping("/airlines")
    APIResponse<List<Airline>> getAirlines() {
        return APIResponse.<List<Airline>>builder()
                .result(adminService.getAirlines())
                .build();
    }

    // GET LIST AIRCRAFT(FULL AIRPORT)
    @GetMapping("/aircrafts")
    APIResponse<List<Aircraft>> getAircraft() {
        return APIResponse.<List<Aircraft>>builder()
                .result(adminService.getAircrafts())
                .build();
    }

    // GET LIST AIRCRAFT(FULL AIRPORT)
    @PostMapping("/flights/search")
    APIResponse<List<FlightResponse>> getFlights(@Valid @RequestBody SearchFlightRequest request) {
        return APIResponse.<List<FlightResponse>>builder()
                .result(flightService.searchFlights(request))
                .build();
    }

    @PostMapping("/flights/search/round-trip")
    APIResponse<RoundTripFlightResponse> getRoundTripFlights(@Valid @RequestBody RoundTripSearchFlightRequest request) {
        return APIResponse.<RoundTripFlightResponse>builder()
                .result(flightService.searchRoundTripFlights(request))
                .build();
    }

    // GET LIST AIRCRAFT(FULL AIRPORT)
    @GetMapping("/flights")
    APIResponse<List<Flight>> getAllFlights() {
        return APIResponse.<List<Flight>>builder()
                .result(flightService.getAllFlights())
                .build();
    }

    // GET LIST BOOKINGS(FULL BOOKINGS)
    @GetMapping("/bookings")
    APIResponse<List<Booking>> getBookings() {
        return APIResponse.<List<Booking>>builder()
                .result(bookingService.getBookings())
                .build();
    }

    @GetMapping("/bookings/{airlineCode}/{aircraftCode}/{airportCode}/{flightNumber}")
    APIResponse<List<Booking>> searchBookings(
            @PathVariable String airlineCode,
            @PathVariable String aircraftCode,
            @PathVariable String airportCode,
            @PathVariable String flightNumber) {

        return APIResponse.<List<Booking>>builder()
                .result(bookingService.searchBookings(airlineCode, aircraftCode, airportCode, flightNumber))
                .build();
    }

    @GetMapping("/bookings/{code}")
    APIResponse<Optional<Booking>> getBookingByCode(@PathVariable String code) {
        return APIResponse.<Optional<Booking>>builder()
                .result(bookingService.getBookingByCode(code))
                .build();
    }

    // GET LIST AIRCRAFT(FULL AIRPORT)
    @GetMapping("payments")
    APIResponse<List<Payment>> getPayments() {
        return APIResponse.<List<Payment>>builder()
                .result(paymentService.getPayments())
                .build();
    }

    // GET LIST USER(FULL INFO)
    @GetMapping("/users")
    APIResponse<List<UserResponse>> getUsers() {
        return APIResponse.<List<UserResponse>>builder()
                .result(userService.getUsers())
                .build();
    }

    // GET LIST USER(FULL INFO)
    @GetMapping("/users/{email}")
    APIResponse<UserResponse> findUser(@PathVariable String email) {
        return APIResponse.<UserResponse>builder()
                .result(userService.findByEmail(email))
                .build();
    }

    @PutMapping("/disable/{email}")
    public APIResponse<UserResponse> disableUser(@PathVariable String email) {
        return APIResponse.<UserResponse>builder()
                .result(userService.disableUser(email))
                .build();
    }
}
