package com.example.AirPlaneTicketSale.Controller;

import java.time.LocalDateTime;
import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.*;
import com.example.AirPlaneTicketSale.DTO.Respone.*;
import com.example.AirPlaneTicketSale.Entity.*;
import com.example.AirPlaneTicketSale.Service.AdminService;
import com.example.AirPlaneTicketSale.Service.FlightServiceImpl;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AdminController {
    AdminService adminService;
    FlightServiceImpl flightService;

    @PostMapping("{airlineCode}/{aircraftCode}/{departureCode}/{destinationCode}/flight")
    APIResponse<FlightResponse> createFlight(
            @PathVariable String airlineCode,
            @PathVariable String aircraftCode,
            @PathVariable String departureCode,
            @PathVariable String destinationCode,
            @RequestBody @Valid CreateFlightRequest request) {
        APIResponse<FlightResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(flightService.createFlight(airlineCode, aircraftCode, departureCode,destinationCode, request));
        return apiResponse;
    }

    @PostMapping("/airport")
    APIResponse<AirportResponse> createAirport(@RequestBody @Valid CreateAirportRequest request) {
        APIResponse<AirportResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.createAirport(request));
        return apiResponse;
    }

    @PostMapping("/aircraft/{airlineCode}")
    APIResponse<AircraftResponse> createAircraft(@PathVariable String airlineCode, @RequestBody @Valid CreateAircraftRequest request) {
        APIResponse<AircraftResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.createAircraft(airlineCode, request));
        return apiResponse;
    }

    @PostMapping("/airline")
    APIResponse<AirlineResponse> createAirline(@RequestBody @Valid CreateAirlineRequest request) {
        APIResponse<AirlineResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.createAirline(request));
        return apiResponse;
    }

    @PutMapping("/airline/update/{code}")
    APIResponse<AirlineResponse> updateAirline(@PathVariable String code, @RequestBody UpdateAirlineRequest request) {
        APIResponse<AirlineResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.updateAirline(code, request));
        return apiResponse;
    }

    @PutMapping("/airport/{code}")
    APIResponse<AirportResponse> updateAirport(@PathVariable String code, @RequestBody UpdateAirportRequest request) {
        APIResponse<AirportResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.updateAirport(code, request));
        return apiResponse;
    }

    @PutMapping("/aircraft/{code}")
    APIResponse<AircraftResponse> updateAircraft(@PathVariable String code, @RequestBody UpdateAircraftRequest request) {
        APIResponse<AircraftResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.updateAircraft(code, request));
        return apiResponse;
    }

    @PutMapping("/flight/{code}")
    APIResponse<FlightResponse> updateFlight(@PathVariable String code, @RequestBody UpdateFlightRequest request) {
        APIResponse<FlightResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.updateFlight(code, request));
        return apiResponse;
    }


    // GET LIST USER(FULL INFO)
    @GetMapping("/users")
    APIResponse<List<User>> getUsers() {
        return APIResponse.<List<User>>builder().result(adminService.getUsers()).build();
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
    @GetMapping("/aircraft")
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

    // GET LIST AIRCRAFT(FULL AIRPORT)
    @GetMapping("/flights")
    APIResponse<List<Flight>> getAllFlights() {
        return APIResponse.<List<Flight>>builder()
                .result(adminService.getAllFlights())
                .build();
    }

    // GET LIST AIRCRAFT(FULL AIRPORT)
    @GetMapping("/bookings")
    APIResponse<List<Booking>> getBookings() {
        return APIResponse.<List<Booking>>builder()
                .result(adminService.getBookings())
                .build();
    }

    @GetMapping("/bookings/{airlineCode}/{aircraftCode}/{airportCode}/{flightNumber}")
    APIResponse<List<Booking>> searchBookings(
            @PathVariable String airlineCode,
            @PathVariable String aircraftCode,
            @PathVariable String airportCode,
            @PathVariable String flightNumber) {

        return APIResponse.<List<Booking>>builder()
                .result(adminService.getBookings(airlineCode, aircraftCode, airportCode, flightNumber))
                .build();
    }

    // GET LIST AIRCRAFT(FULL AIRPORT)
    @GetMapping("payments")
    APIResponse<List<Payment>> getPayments() {
        return APIResponse.<List<Payment>>builder()
                .result(adminService.getPayments())
                .build();
    }

    @PutMapping("/disable/{email}")
    public APIResponse<UserResponse> disableUser(@PathVariable String email){
        return APIResponse.<UserResponse>builder()
                .result(adminService.disableUser(email))
                .build();
    }

//    Should not delete user.
//    @DeleteMapping("deleteUser/{email}")
//    String deleteUser(@PathVariable String email){
//        adminService.deleteUser(email);
//        return "Deleted user.";
//    }
}
