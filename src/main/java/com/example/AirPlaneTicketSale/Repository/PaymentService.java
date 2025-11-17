package com.example.AirPlaneTicketSale.Repository;

import com.example.AirPlaneTicketSale.DTO.Request.PaymentRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.PaymentGatewayResponse;
import com.example.AirPlaneTicketSale.Entity.Payment;

public interface PaymentService {
    Payment initiatePayment(Long bookingId, PaymentRequest request);

    Payment handlePaymentCallback(String transactionRef, PaymentGatewayResponse response); // idempotent

    Payment refunded(String transactionRef);
}
