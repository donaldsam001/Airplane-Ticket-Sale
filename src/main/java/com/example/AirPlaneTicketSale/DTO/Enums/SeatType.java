package com.example.AirPlaneTicketSale.DTO.Enums;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
public enum SeatType {
    ECONOMY(new BigDecimal("100.00")),
    PREMIUM_ECONOMY(new BigDecimal("180.00")),
    BUSINESS(new BigDecimal("350.00")),
    FIRST_CLASS(new BigDecimal("600.00"));

    private final BigDecimal basePrice;

    SeatType(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }
}