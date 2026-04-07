package com.smallcase.useq.api.clients;

import com.smallcase.useq.api.endpoints.PlatformEndpoints;
import com.smallcase.useq.config.ApiConfig;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PlatformApiClient {

    private final String authToken;

    public PlatformApiClient(String authToken) {
        this.authToken = authToken;
    }

    public Response initiateOnboarding(String phone) {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .body("{\"phone\": \"" + phone + "\"}")
                .post(PlatformEndpoints.INITIATE_ONBOARDING);
    }

    public Response getOnboardingStatus() {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .get(PlatformEndpoints.ONBOARDING_STATUS);
    }

    public Response placeOrder(Object orderRequest) {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .body(orderRequest)
                .post(PlatformEndpoints.PLACE_ORDER);
    }

    public Response getOrderStatus(String orderId) {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .pathParam("orderId", orderId)
                .get(PlatformEndpoints.ORDER_STATUS);
    }

    public Response getPortfolio() {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .get(PlatformEndpoints.PORTFOLIO);
    }

    public Response getHoldings() {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .get(PlatformEndpoints.HOLDINGS);
    }

    public Response getWalletBalance() {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .get(PlatformEndpoints.WALLET_BALANCE);
    }

    public Response getFxQuote(String amount, String currency) {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .queryParam("amount", amount)
                .queryParam("currency", currency)
                .get(PlatformEndpoints.FX_QUOTE);
    }

    public Response getMarketStatus() {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .get(PlatformEndpoints.MARKET_STATUS);
    }

    public Response cancelOrder(String orderId) {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .pathParam("orderId", orderId)
                .post(PlatformEndpoints.CANCEL_ORDER);
    }

    public Response getOrderHistory() {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .get(PlatformEndpoints.ORDER_HISTORY);
    }

    public Response getTransactionId() {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .get(PlatformEndpoints.TRANSACTION_ID);
    }

    public Response addFunds(double amountInr) {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .body("{\"amount\": " + amountInr + ", \"currency\": \"INR\"}")
                .post(PlatformEndpoints.ADD_FUNDS);
    }

    public Response withdrawFunds(double amountUsd) {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .body("{\"amount\": " + amountUsd + ", \"currency\": \"USD\"}")
                .post(PlatformEndpoints.WITHDRAW_FUNDS);
    }

    public Response placeBatchOrder(Object batchOrderRequest) {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .body(batchOrderRequest)
                .post(PlatformEndpoints.BATCH_ORDER);
    }

    public Response getBatchOrderStatus(String batchId) {
        return given()
                .spec(ApiConfig.platformSpec())
                .header("Authorization", "Bearer " + authToken)
                .pathParam("batchId", batchId)
                .get(PlatformEndpoints.BATCH_ORDER_STATUS);
    }
}
