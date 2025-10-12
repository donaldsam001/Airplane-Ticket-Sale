package com.example.AirPlaneTicketSale.DTO.Request;

import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
public class CancelRequest {
    /** Optional cancellation reason (e.g., "customer request", "flight cancelled") */
    private String reason;

    /** Whether a refund should be processed */
    private boolean refundRequested;

    /** Optional refund amount if partial refund applies */
    private BigDecimal refundAmount;
}
