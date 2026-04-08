package com.smallcase.useq.api.models;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class BatchOrderRequest {
    private String basketId;
    private String type;       // MARKET or AMO
    private String currency;   // USD or INR
    private List<BatchOrderItem> orders;
}
