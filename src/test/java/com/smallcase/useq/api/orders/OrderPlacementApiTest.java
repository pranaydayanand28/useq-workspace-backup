package com.smallcase.useq.api.orders;

import com.smallcase.useq.api.BaseApiTest;
import com.smallcase.useq.api.models.OrderRequest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Order Placement API")
public class OrderPlacementApiTest extends BaseApiTest {

    @Test(groups = {"smoke", "api", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify transaction ID is unique for buy order — US_EQ_BE_PLAT_001")
    public void testTransactionIdUniqueBuyOrder() {
        OrderRequest order1 = OrderRequest.builder()
                .symbol("AAPL").side("BUY").type("MARKET")
                .amount(100.0).currency("USD").build();
        OrderRequest order2 = OrderRequest.builder()
                .symbol("AAPL").side("BUY").type("MARKET")
                .amount(100.0).currency("USD").build();

        Response res1 = apiClient.placeOrder(order1);
        Response res2 = apiClient.placeOrder(order2);

        Assert.assertEquals(res1.statusCode(), 200);
        Assert.assertEquals(res2.statusCode(), 200);

        String txnId1 = res1.jsonPath().getString("transactionId");
        String txnId2 = res2.jsonPath().getString("transactionId");

        Assert.assertNotEquals(txnId1, txnId2, "Transaction IDs must be unique across orders");
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify buy order placement returns valid order response")
    public void testBuyOrderPlacement() {
        OrderRequest order = OrderRequest.builder()
                .symbol("TSLA").side("BUY").type("MARKET")
                .amount(50.0).currency("USD").build();

        Response res = apiClient.placeOrder(order);
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("orderId"));
        Assert.assertNotNull(res.jsonPath().getString("status"));
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify sell order placement returns valid order response")
    public void testSellOrderPlacement() {
        OrderRequest order = OrderRequest.builder()
                .symbol("AAPL").side("SELL").type("MARKET")
                .quantity(0.5).currency("USD").build();

        Response res = apiClient.placeOrder(order);
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("orderId"));
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify order placement with amount below minimum is rejected")
    public void testOrderBelowMinimumAmount() {
        OrderRequest order = OrderRequest.builder()
                .symbol("AAPL").side("BUY").type("MARKET")
                .amount(0.001).currency("USD").build();

        Response res = apiClient.placeOrder(order);
        Assert.assertTrue(res.statusCode() == 400 || res.statusCode() == 422,
                "Order below minimum should be rejected");
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify order placement with insufficient funds is rejected")
    public void testOrderInsufficientFunds() {
        OrderRequest order = OrderRequest.builder()
                .symbol("AAPL").side("BUY").type("MARKET")
                .amount(999999.0).currency("USD").build();

        Response res = apiClient.placeOrder(order);
        Assert.assertTrue(res.statusCode() == 400 || res.statusCode() == 422,
                "Order with insufficient funds should be rejected");
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify fractional quantity order is accepted")
    public void testFractionalQuantityOrder() {
        OrderRequest order = OrderRequest.builder()
                .symbol("AMZN").side("BUY").type("MARKET")
                .quantity(0.123).currency("USD").build();

        Response res = apiClient.placeOrder(order);
        Assert.assertEquals(res.statusCode(), 200, "Fractional quantity order should be accepted");
    }
}
