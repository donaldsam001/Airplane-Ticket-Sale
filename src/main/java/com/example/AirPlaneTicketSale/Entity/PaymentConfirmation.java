package com.example.AirPlaneTicketSale.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.AirPlaneTicketSale.DTO.Enums.PaymentMethod;
import com.example.AirPlaneTicketSale.DTO.Enums.PaymentStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
// @Entity
public class PaymentConfirmation {
    /** Unique reference/transaction ID from payment gateway */
    String transactionRef;

    /** Total amount paid */
    BigDecimal amount;

    /** Payment method used */
    PaymentMethod paymentMethod;

    /** Payment status as reported by the payment provider (COMPLETED, FAILED, etc.) */
    PaymentStatus paymentStatus;

    /** Timestamp of when payment was completed */
    LocalDateTime paidAt;

    /** Optional message or raw response data from gateway (for logging/audit) */
    String gatewayResponse;

    /** Optional: currency code (if multi-currency support is needed) */
    //    private String currency;
}
