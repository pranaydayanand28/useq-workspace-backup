package com.smallcase.useq.api.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BatchOrderItem {
    private String symbol;
    private String side;       // BUY or SELL
    private Double weight;     // portfolio weight percentage
    private Double amount;     // absolute amount in currency
    private Double quantity;   // fractional share quantity
    private String currency;   // USD or INR
}
