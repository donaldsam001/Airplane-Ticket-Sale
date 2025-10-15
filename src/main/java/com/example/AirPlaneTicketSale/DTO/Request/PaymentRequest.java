package com.example.AirPlaneTicketSale.DTO.Request;

import com.example.AirPlaneTicketSale.Entity.Booking;
import com.example.AirPlaneTicketSale.Entity.PaymentMethod;
import com.example.AirPlaneTicketSale.Entity.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentRequest {
    String transactionRef;
    BigDecimal amount;
    PaymentMethod paymentMethod; // CREDIT_CARD, PAYPAL, BANK_TRANSFER, WALLET etc.
    String gatewayResponse;
}
