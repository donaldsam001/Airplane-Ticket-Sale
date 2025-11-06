package com.example.AirPlaneTicketSale.Controller;

import com.example.AirPlaneTicketSale.DTO.Request.*;
import com.example.AirPlaneTicketSale.DTO.Respone.APIResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.BookingResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.PaymentGatewayResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.UserResponse;
import com.example.AirPlaneTicketSale.Entity.Payment;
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

//    // Step 1: Initiate payment (from booking)
//    @PostMapping("/payment/initiate/{bookingId}")
//    public APIResponse<Payment> initiatePayment(
//            @PathVariable Long bookingId, @RequestBody @Valid PaymentRequest request) {
//
//        APIResponse<Payment> response = new APIResponse<>();
//        Payment payment = paymentService.initiatePayment(bookingId, request);
//        response.setResult(payment);
//        response.setMessage("Payment initiated successfully.");
//        return response;
//    }

    @PostMapping("/payment/callback/{transactionRef}")
    public APIResponse<Payment> handlePaymentCallback(@PathVariable String transactionRef, @RequestBody PaymentGatewayResponse callbackResponse) {
        APIResponse<Payment> response = new APIResponse<>();
        Payment payment = paymentService.handlePaymentCallback(transactionRef, callbackResponse);
        response.setResult(payment);
        response.setMessage("Payment status updated from gateway.");
        return response;
    }

    @PostMapping("/payment/refund/{transactionRef}")
    public APIResponse<Payment> refundedPayment(@PathVariable String transactionRef){
        APIResponse<Payment> response = new APIResponse<>();
        Payment payment = paymentService.refunded(transactionRef);
        response.setResult(payment);
        response.setMessage("Refunded payment for user.");
        return response;
    }

    @PostMapping("{flightNumber}/booking")
    APIResponse<BookingResponse> createBooking(@PathVariable String flightNumber, @RequestBody @Valid CreateBookingRequest request) {
        APIResponse<BookingResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(bookingService.createBooking(flightNumber, request));

        return apiResponse;
    }

    @PostMapping("booking/{bookingCode}/cancel")
    APIResponse<BookingResponse> cancelBooking(@PathVariable String bookingCode, @RequestBody @Valid CancelRequest request) {
        APIResponse<BookingResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(bookingService.cancelBooking(bookingCode, request));

        return apiResponse;
    }

    @PostMapping()
    APIResponse<UserResponse> createUser(@RequestBody @Valid UserRegistrationRequest request) {
        APIResponse<UserResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(userService.register(request));

        return apiResponse;
    }

    @GetMapping("myInfo/{email}")
    APIResponse<User> getMyInfo(@PathVariable String email) {
        return APIResponse.<User>builder().result(userService.findByEmail(email)).build();
    }

    @PutMapping("update/{email}")
    UserResponse updateUser(@PathVariable String email, @RequestBody UserUpdateRequest request){
        return userService.updateUser(email,request);
    }

    @PutMapping("/booking/{code}")
    APIResponse<BookingResponse> updateBooking(@PathVariable String code, @RequestBody UpdateBookingRequest request) {
        APIResponse<BookingResponse> apiResponse = new APIResponse<>();
        apiResponse.setResult(bookingService.updateBooking(code, request));
        return apiResponse;
    }

    //    @PostMapping("/booking")
    //    APIResponse<UserResponse> createBooking(@RequestBody @Valid CreateBookingRequest request){
    //        APIResponse<UserResponse> apiResponse = new APIResponse<>();
    //        apiResponse.setResult(userService.register(request));
    //
    //        return apiResponse;
    //    }
}
