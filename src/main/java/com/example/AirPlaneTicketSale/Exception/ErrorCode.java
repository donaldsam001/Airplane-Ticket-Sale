package com.example.AirPlaneTicketSale.Exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    UNAUTHENTICATED(1006, "Unauthenticated"),
    USER_NOT_EXISTED(1004, "User not exited"),
    USER_EXISTED(1005, "User exited"),
    INVALID_KEY(4004, "Invalid massage key."),
    USERNAME_INVALID(1044, "Username must have 3 -> 20 characters."),
    PASSWORD_INVALID(1045, "Password must be at least 8 characters, contain A-z, !@#..."),
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized error"),
    ERROR_NAME(1061, "Just use A-> z characters."),
    ERROR_EMAIL(1062, "Email must include @, and size <= 40."),
    ERROR_PHONE(1063, "Phone numbers must have 5 -> 10 characters."),
    INVALID_TOTAL_SEATS(1064, "Total seats must have at least 50 - 300 seats."),
    INVALID_PRICE(1065, "Price > 0."),
    INVALID_AVAILABLE_SEATS(1066, "The available seat must < total seats."),
    USER_ALREADY_DISABLED(8000,"User already disable."),
    // ==== NOT FOUND ERRORS (1000–1069) ====
    AIRLINE_NOT_FOUND(1071, "Airline not found in the system."),
    AIRCRAFT_NOT_FOUND(1072, "Aircraft not found in the system."),
    AIRPORT_NOT_FOUND(1073, "Airport not found in the system."),
    FLIGHT_NOT_FOUND(1074, "Flight not found in the system."),
    BOOKING_NOT_FOUND(1075, "Booking not found in the system."),
    PASSENGER_NOT_FOUND(1076, "Passenger not found in the system."),
    TICKET_NOT_FOUND(1077, "Ticket not found in the system."),
    PAYMENT_NOT_FOUND(1078, "Payment not found in the system."),

   // ==== ALREADY EXISTS ERRORS (1080–1089) ====
    AIRLINE_EXISTED(1081, "Airline already exists."),
    AIRCRAFT_EXISTED(1082, "Aircraft already exists."),
    AIRPORT_EXISTED(1083, "Airport already exists."),
    FLIGHT_EXISTED(1084, "Flight already exists."),
    BOOKING_EXISTED(1085, "Booking already exists."),
    PASSENGER_EXISTED(1086, "Passenger already exists."),
    TICKET_EXISTED(1087, "Ticket already exists."),
    PAYMENT_EXISTED(1088, "Payment already exists." ),
    EXISTED(4444, "Field already exists.");

    ErrorCode(int code, String massage) {
        this.code = code;
        this.massage = massage;
    }

    private final int code;
    private final String massage;
}