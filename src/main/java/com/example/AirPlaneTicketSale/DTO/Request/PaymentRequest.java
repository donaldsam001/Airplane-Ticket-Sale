package com.example.AirPlaneTicketSale.DTO.Request;

import java.math.BigDecimal;

import com.example.AirPlaneTicketSale.Entity.PaymentMethod;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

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
