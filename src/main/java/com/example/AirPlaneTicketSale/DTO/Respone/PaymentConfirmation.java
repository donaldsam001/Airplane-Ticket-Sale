package com.example.AirPlaneTicketSale.DTO.Respone;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.AirPlaneTicketSale.Entity.PaymentMethod;
import com.example.AirPlaneTicketSale.Entity.PaymentStatus;

public class PaymentConfirmation {
    /** Unique reference/transaction ID from payment gateway */
    private String transactionRef;

    /** Total amount paid */
    private BigDecimal amount;

    /** Payment method used */
    private PaymentMethod paymentMethod;

    /** Payment status as reported by the payment provider (COMPLETED, FAILED, etc.) */
    private PaymentStatus paymentStatus;

    /** Timestamp of when payment was completed */
    private LocalDateTime paidAt;

    /** Optional message or raw response data from gateway (for logging/audit) */
    private String gatewayResponse;

    /** Optional: currency code (if multi-currency support is needed) */
    private String currency;

    public PaymentConfirmation() {}

    public PaymentConfirmation(
            String transactionRef,
            BigDecimal amount,
            PaymentMethod paymentMethod,
            PaymentStatus paymentStatus,
            LocalDateTime paidAt,
            String gatewayResponse,
            String currency) {
        this.transactionRef = transactionRef;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.paidAt = paidAt;
        this.gatewayResponse = gatewayResponse;
        this.currency = currency;
    }

    // --- Getters & Setters ---

    public String getTransactionRef() {
        return transactionRef;
    }

    public void setTransactionRef(String transactionRef) {
        this.transactionRef = transactionRef;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDateTime getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(LocalDateTime paidAt) {
        this.paidAt = paidAt;
    }

    public String getGatewayResponse() {
        return gatewayResponse;
    }

    public void setGatewayResponse(String gatewayResponse) {
        this.gatewayResponse = gatewayResponse;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
