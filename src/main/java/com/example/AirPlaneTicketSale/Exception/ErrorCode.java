package com.example.AirPlaneTicketSale.Exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized error", HttpStatus.BAD_REQUEST),
    UNAUTHENTICATED(1006, "Unauthenticated", HttpStatus.UNAUTHORIZED),

    INVALID_TOKEN(1067, "Invalid token.", HttpStatus.BAD_REQUEST),
    INVALID_KEY(4004, "Invalid massage key.", HttpStatus.BAD_REQUEST),
    USERNAME_INVALID(1044, "Username must have {min} -> 20 characters.", HttpStatus.BAD_REQUEST),
    PASSWORD_INVALID(1045, "Password must be at least 8 characters, contain A-z, !@#...", HttpStatus.BAD_REQUEST),
    INVALID_NAME(1061, "Just use A-> z characters.", HttpStatus.BAD_REQUEST),
    INVALID_EMAIL(1062, "Email must include @, and size <= 40.", HttpStatus.BAD_REQUEST),
    INVALID_PHONE(1063, "Phone numbers must have {min} -> 11 numbers.", HttpStatus.BAD_REQUEST),
    INVALID_TOTAL_SEATS(1064, "Total seats must have at least {min} - 300 seats.", HttpStatus.BAD_REQUEST),
    INVALID_PRICE(1065, "Price > 0.", HttpStatus.BAD_REQUEST),
    INVALID_AVAILABLE_SEATS(1066, "The available seat must < total seats.", HttpStatus.BAD_REQUEST),

    USER_ALREADY_DISABLED(8000, "User already disable.", HttpStatus.BAD_REQUEST),

    // ==== NOT FOUND ERRORS (1000–1069) ====
    USER_NOT_EXISTED(1004, "User not exited", HttpStatus.BAD_REQUEST),
    AIRLINE_NOT_FOUND(1071, "Airline not found in the system.", HttpStatus.BAD_REQUEST),
    AIRCRAFT_NOT_FOUND(1072, "Aircraft not found in the system.", HttpStatus.BAD_REQUEST),
    AIRPORT_NOT_FOUND(1073, "Airport not found in the system.", HttpStatus.BAD_REQUEST),
    FLIGHT_NOT_FOUND(1074, "Flight not found in the system.", HttpStatus.BAD_REQUEST),
    BOOKING_NOT_FOUND(1075, "Booking not found in the system.", HttpStatus.BAD_REQUEST),
    PASSENGER_NOT_FOUND(1076, "Passenger not found in the system.", HttpStatus.BAD_REQUEST),
    TICKET_NOT_FOUND(1077, "Ticket not found in the system.", HttpStatus.BAD_REQUEST),
    PAYMENT_NOT_FOUND(1078, "Payment not found in the system.", HttpStatus.BAD_REQUEST),

    // ==== ALREADY EXISTS ERRORS (1080–1089) ====
    USER_EXISTED(1005, "User exited", HttpStatus.BAD_REQUEST),
    AIRLINE_EXISTED(1081, "Airline already exists.", HttpStatus.BAD_REQUEST),
    AIRCRAFT_EXISTED(1082, "Aircraft already exists.", HttpStatus.BAD_REQUEST),
    AIRPORT_EXISTED(1083, "Airport already exists.", HttpStatus.BAD_REQUEST),
    FLIGHT_EXISTED(1084, "Flight already exists.", HttpStatus.BAD_REQUEST),
    BOOKING_EXISTED(1085, "Booking already exists.", HttpStatus.BAD_REQUEST),
    PASSENGER_EXISTED(1086, "Passenger already exists.", HttpStatus.BAD_REQUEST),
    TICKET_EXISTED(1087, "Ticket already exists.", HttpStatus.BAD_REQUEST),
    PAYMENT_EXISTED(1088, "Payment already exists.", HttpStatus.BAD_REQUEST),
    EXISTED(4444, "Field already exists.", HttpStatus.BAD_REQUEST);

    ErrorCode(int code, String message, HttpStatusCode statusCode) {
        this.code = code;
        this.message = message;
        this.statusCode = statusCode;
    }

    private final int code;
    private final String message;
    private final HttpStatusCode statusCode;
}
