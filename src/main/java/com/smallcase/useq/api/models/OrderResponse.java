package com.smallcase.useq.api.models;

import lombok.Data;

@Data
public class OrderResponse {
    private String orderId;
    private String transactionId;
    private String status;       // FILLED, UNFILLED, PARTIALLY_FILLED, FAILED, CANCELLED, UNKNOWN
    private String symbol;
    private String side;
    private Double filledQuantity;
    private Double filledAmount;
    private Double averagePrice;
    private String createdAt;
    private String updatedAt;
}
