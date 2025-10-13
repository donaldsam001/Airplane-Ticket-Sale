package com.example.AirPlaneTicketSale.Controller;

import com.example.AirPlaneTicketSale.DTO.Request.CreateAircraftRequest;
import com.example.AirPlaneTicketSale.DTO.Request.CreateAirlineRequest;
import com.example.AirPlaneTicketSale.DTO.Request.CreateAirportRequest;
import com.example.AirPlaneTicketSale.DTO.Request.CreateFlightRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.*;
import com.example.AirPlaneTicketSale.Service.AdminService;
import com.example.AirPlaneTicketSale.Service.FlightServiceImpl;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AdminController {
    AdminService adminService;
    FlightServiceImpl flightService;

    @PostMapping("/flight")
    APIResponse<FlightResponse> createFlight(@RequestBody @Valid CreateFlightRequest request) {
        APIResponse<FlightResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(flightService.createFlight(request));
        return apiResponse;
    }

    @PostMapping("/airport")
    APIResponse<AirportResponse> createAirport(@RequestBody @Valid CreateAirportRequest request) {
        APIResponse<AirportResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.createAirport(request));
        return apiResponse;
    }

    @PostMapping("/aircraft")
    APIResponse<AircraftResponse> createAircraft(@RequestBody @Valid CreateAircraftRequest request) {
        APIResponse<AircraftResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.createAircraft(request));
        return apiResponse;
    }

    @PostMapping("/airline")
    APIResponse<AirlineResponse> createAirline(@RequestBody @Valid CreateAirlineRequest request) {
        APIResponse<AirlineResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(adminService.createAirline(request));
        return apiResponse;
    }
}
