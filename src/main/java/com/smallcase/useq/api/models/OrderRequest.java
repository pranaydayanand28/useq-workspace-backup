package com.smallcase.useq.api.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderRequest {
    private String symbol;
    private String side;        // BUY or SELL
    private String type;        // MARKET, LIMIT, AMO
    private Double quantity;
    private Double amount;
    private String currency;    // USD or INR
    private Double limitPrice;
    private String timeInForce; // DAY, GTC
}
