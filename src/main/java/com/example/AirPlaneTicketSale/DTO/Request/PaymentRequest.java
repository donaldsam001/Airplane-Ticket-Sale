package com.example.AirPlaneTicketSale.DTO.Request;

import com.example.AirPlaneTicketSale.DTO.Enums.PaymentMethod;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentRequest {
    String transactionRef;
    PaymentMethod paymentMethod; // CREDIT_CARD, PAYPAL, BANK_TRANSFER, WALLET etc.
    String gatewayResponse;
}
