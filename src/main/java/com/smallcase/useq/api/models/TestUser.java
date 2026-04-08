package com.smallcase.useq.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TestUser {
    private String configId;
    private String phone;
    private String email;
    private String pan;
    private String onboardingStatus;
    private String bankLinked;
    private String brokerAccountStatus;
    private Double walletBalanceUsd;
    private String holdingsState;
    private String samId;
    private String description;
}
