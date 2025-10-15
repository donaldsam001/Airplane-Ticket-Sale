package com.example.AirPlaneTicketSale.Controller;

import java.util.List;
import java.util.UUID;

import com.example.AirPlaneTicketSale.DTO.Request.CreateBookingRequest;
import com.example.AirPlaneTicketSale.DTO.Request.PaymentRequest;
import com.example.AirPlaneTicketSale.DTO.Request.UserRegistrationRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.APIResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.BookingResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.PaymentGatewayResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.UserResponse;
import com.example.AirPlaneTicketSale.Entity.Payment;
import com.example.AirPlaneTicketSale.Entity.PaymentMethod;
import com.example.AirPlaneTicketSale.Entity.PaymentStatus;
import com.example.AirPlaneTicketSale.Entity.User;
import com.example.AirPlaneTicketSale.Service.BookingServiceImpl;
import com.example.AirPlaneTicketSale.Service.PaymentServiceImpl;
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
    PaymentServiceImpl paymentService;


    // Step 1: Initiate payment (from booking)
    @PostMapping("/payment/initiate/{bookingId}")
    public APIResponse<Payment> initiatePayment(
            @PathVariable Long bookingId,
            @RequestBody @Valid PaymentRequest request) {

        APIResponse<Payment> response = new APIResponse<>();
        Payment payment = paymentService.initiatePayment(bookingId, request);
        response.setResult(payment);
        response.setMessage("Payment initiated successfully.");
        return response;
    }

    // Step 2: Handle callback from payment gateway
    @PostMapping("/payment/callback")
    public APIResponse<Payment> handlePaymentCallback(@RequestBody PaymentGatewayResponse callbackResponse) {
        APIResponse<Payment> response = new APIResponse<>();
        Payment payment = paymentService.handlePaymentCallback(callbackResponse);
        response.setResult(payment);
        response.setMessage("Payment status updated from gateway.");
        return response;
    }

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


//    @GetMapping()
//    APIResponse<List<User>> getMyInfo() {
//        return APIResponse.<List<User>>builder().result(userService.getUsers()).build();
//    }


    //    @PostMapping("/booking")
    //    APIResponse<UserResponse> createBooking(@RequestBody @Valid CreateBookingRequest request){
    //        APIResponse<UserResponse> apiResponse = new APIResponse<>();
    //        apiResponse.setResult(userService.register(request));
    //
    //        return apiResponse;
    //    }

}