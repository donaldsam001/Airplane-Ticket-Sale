package com.example.AirPlaneTicketSale.DTO.Request;

import java.math.BigDecimal;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
public class CancelRequest {
    /** Optional cancellation reason (e.g., "customer request", "flight cancelled") */
    private String reason;

    /** Whether a refund should be processed */
//    private boolean refundRequested;

    /** Optional refund amount if partial refund applies */
//    private BigDecimal refundAmount;
}
