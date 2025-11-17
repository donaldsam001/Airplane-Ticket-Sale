package com.example.AirPlaneTicketSale.DTO.Respone;

import com.example.AirPlaneTicketSale.DTO.Enums.PaymentMethod;
import com.example.AirPlaneTicketSale.DTO.Enums.PaymentStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE) // ATTRIBUTE DEFAULT IS PRIVATE
public class PaymentGatewayResponse {
    //    String transactionRef;
    PaymentMethod paymentMethod; // CREDIT_CARD, PAYPAL, BANK_TRANSFER, WALLET etc.
    PaymentStatus status; // PENDING, PAID, FAILED, REFUNDED
    String gatewayResponse; // optional raw response or message
}
