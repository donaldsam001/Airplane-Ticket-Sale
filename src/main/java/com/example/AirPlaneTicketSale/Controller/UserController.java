package com.example.AirPlaneTicketSale.Controller;

import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.CreateBookingRequest;
import com.example.AirPlaneTicketSale.DTO.Request.UserRegistrationRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.APIResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.BookingResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.UserResponse;
import com.example.AirPlaneTicketSale.Entity.User;
import com.example.AirPlaneTicketSale.Service.BookingServiceImpl;
import com.example.AirPlaneTicketSale.Service.UserServiceImpl;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserController {
    UserServiceImpl userService;
    BookingServiceImpl bookingService;

    @PostMapping("/booking")
    APIResponse<BookingResponse> createBooking(@RequestBody @Valid CreateBookingRequest request) {
        APIResponse<BookingResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(bookingService.createBooking(request));

        return apiResponse;
    }

    @PostMapping()
    APIResponse<UserResponse> createUser(@RequestBody @Valid UserRegistrationRequest request) {
        APIResponse<UserResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(userService.register(request));

        return apiResponse;
    }

    @GetMapping()
    APIResponse<List<User>> getUsers() {
        return APIResponse.<List<User>>builder().result(userService.getUsers()).build();
    }

    //    @PostMapping("/booking")
    //    APIResponse<UserResponse> createBooking(@RequestBody @Valid CreateBookingRequest request){
    //        APIResponse<UserResponse> apiResponse = new APIResponse<>();
    //        apiResponse.setResult(userService.register(request));
    //
    //        return apiResponse;
    //    }

}
