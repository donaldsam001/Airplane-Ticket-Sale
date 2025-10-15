package com.example.AirPlaneTicketSale.DTO.Respone;

import com.example.AirPlaneTicketSale.Entity.Booking;
import com.example.AirPlaneTicketSale.Entity.PaymentMethod;
import com.example.AirPlaneTicketSale.Entity.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Data // generate getter, setter, constructor...
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE) // ATTRIBUTE DEFAULT IS PRIVATE
public class PaymentGatewayResponse {
    String transactionRef;
    BigDecimal amount;
    PaymentMethod paymentMethod; // CREDIT_CARD, PAYPAL, BANK_TRANSFER, WALLET etc.
    PaymentStatus status; // PENDING, PAID, FAILED, REFUNDED
    String gatewayResponse; // optional raw response or message
}
