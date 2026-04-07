package com.smallcase.useq.api.orders;

import com.smallcase.useq.api.BaseApiTest;
import com.smallcase.useq.api.models.BatchOrderItem;
import com.smallcase.useq.api.models.BatchOrderRequest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Arrays;

@Feature("Batch Order API")
public class BatchOrderApiTest extends BaseApiTest {

    @BeforeClass(alwaysRun = true)
    @Override
    public void setUp() {
        initApiClientForUser("U-01");
    }

    @Test(groups = {"smoke", "api", "orders", "smt", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify batch buy order returns a batchId and ACCEPTED status — US_EQ_BE_BATCH_001")
    public void testBatchBuyOrderPlacement() {
        BatchOrderRequest request = BatchOrderRequest.builder()
                .type("MARKET")
                .currency("USD")
                .orders(Arrays.asList(
                        BatchOrderItem.builder().symbol("AAPL").side("BUY").amount(50.0).currency("USD").build(),
                        BatchOrderItem.builder().symbol("TSLA").side("BUY").amount(50.0).currency("USD").build(),
                        BatchOrderItem.builder().symbol("AMZN").side("BUY").amount(50.0).currency("USD").build()
                ))
                .build();

        Response res = apiClient.placeBatchOrder(request);
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("batchId"), "batchId must be present");

        String status = res.jsonPath().getString("status");
        Assert.assertTrue("ACCEPTED".equals(status) || "PLACED".equals(status),
                "Batch order status should be ACCEPTED or PLACED, was: " + status);
    }

    @Test(groups = {"api", "orders", "smt", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify batch order status endpoint returns per-leg status breakdown")
    public void testBatchOrderStatusBreakdown() {
        BatchOrderRequest request = BatchOrderRequest.builder()
                .type("MARKET")
                .currency("USD")
                .orders(Arrays.asList(
                        BatchOrderItem.builder().symbol("AAPL").side("BUY").amount(50.0).currency("USD").build(),
                        BatchOrderItem.builder().symbol("GOOGL").side("BUY").amount(50.0).currency("USD").build()
                ))
                .build();

        Response placeRes = apiClient.placeBatchOrder(request);
        Assert.assertEquals(placeRes.statusCode(), 200);
        String batchId = placeRes.jsonPath().getString("batchId");

        Response statusRes = apiClient.getBatchOrderStatus(batchId);
        Assert.assertEquals(statusRes.statusCode(), 200);
        Assert.assertNotNull(statusRes.jsonPath().getList("orders"),
                "orders list must be present in batch status response");
    }

    @Test(groups = {"api", "orders", "smt", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify batch sell (rebalance exit) order executes for user with holdings")
    public void testBatchSellOrderRebalance() {
        BatchOrderRequest request = BatchOrderRequest.builder()
                .type("MARKET")
                .currency("USD")
                .orders(Arrays.asList(
                        BatchOrderItem.builder().symbol("AAPL").side("SELL").quantity(0.1).currency("USD").build(),
                        BatchOrderItem.builder().symbol("TSLA").side("SELL").quantity(0.1).currency("USD").build()
                ))
                .build();

        Response res = apiClient.placeBatchOrder(request);
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("batchId"));
    }

    @Test(groups = {"api", "orders", "smt", "amo", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify batch AMO order is accepted outside market hours")
    public void testBatchAmoOrderPlacement() {
        BatchOrderRequest request = BatchOrderRequest.builder()
                .type("AMO")
                .currency("USD")
                .orders(Arrays.asList(
                        BatchOrderItem.builder().symbol("MSFT").side("BUY").amount(100.0).currency("USD").build(),
                        BatchOrderItem.builder().symbol("NVDA").side("BUY").amount(100.0).currency("USD").build()
                ))
                .build();

        Response res = apiClient.placeBatchOrder(request);
        Assert.assertEquals(res.statusCode(), 200);
        String status = res.jsonPath().getString("status");
        Assert.assertTrue("ACCEPTED".equals(status) || "PLACED".equals(status),
                "AMO batch order should be accepted");
    }

    @Test(groups = {"api", "orders", "smt", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify batch order rejected when user has insufficient funds")
    public void testBatchOrderInsufficientFunds() {
        initApiClientForUser("U-04");
        BatchOrderRequest request = BatchOrderRequest.builder()
                .type("MARKET")
                .currency("USD")
                .orders(Arrays.asList(
                        BatchOrderItem.builder().symbol("AAPL").side("BUY").amount(999999.0).currency("USD").build()
                ))
                .build();

        Response res = apiClient.placeBatchOrder(request);
        Assert.assertTrue(res.statusCode() == 400 || res.statusCode() == 422,
                "Batch order with insufficient funds should be rejected");
    }

    @Test(groups = {"api", "orders", "smt", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify batch order with empty orders list is rejected")
    public void testBatchOrderEmptyList() {
        BatchOrderRequest request = BatchOrderRequest.builder()
                .type("MARKET")
                .currency("USD")
                .orders(Arrays.asList())
                .build();

        Response res = apiClient.placeBatchOrder(request);
        Assert.assertTrue(res.statusCode() == 400 || res.statusCode() == 422,
                "Batch order with empty orders list must be rejected");
    }
}
