package com.example.AirPlaneTicketSale.DTO.Enums;

public enum FlightStatus {
    SCHEDULED,     // Flight is planned and not yet departed
    BOARDING,      // Passengers are boarding
    DEPARTED,      // Flight has taken off
    IN_FLIGHT,     // Currently in the air
    DELAYED,       // Flight delayed before departure
    ARRIVED,       // Flight has landed successfully
    CANCELLED;     // Flight has been cancelled
}

