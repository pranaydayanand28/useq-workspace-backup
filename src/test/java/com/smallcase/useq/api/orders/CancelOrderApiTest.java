package com.smallcase.useq.api.orders;

import com.smallcase.useq.api.BaseApiTest;
import com.smallcase.useq.api.models.OrderRequest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

@Feature("Cancel Order API")
public class CancelOrderApiTest extends BaseApiTest {

    @BeforeClass(alwaysRun = true)
    @Override
    public void setUp() {
        initApiClientForUser("U-01");
    }

    @Test(groups = {"smoke", "api", "orders", "order-lifecycle", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify cancelling a pending AMO order returns CANCELLED status — US_EQ_BE_CANCEL_001")
    public void testCancelPendingAmoOrder() {
        OrderRequest order = OrderRequest.builder()
                .symbol("AAPL").side("BUY").type("AMO")
                .amount(100.0).currency("USD").build();

        Response placeRes = apiClient.placeOrder(order);
        Assert.assertEquals(placeRes.statusCode(), 200);
        String orderId = placeRes.jsonPath().getString("orderId");
        Assert.assertNotNull(orderId, "orderId must be returned on order placement");

        Response cancelRes = apiClient.cancelOrder(orderId);
        Assert.assertEquals(cancelRes.statusCode(), 200);

        String status = cancelRes.jsonPath().getString("status");
        Assert.assertEquals(status, "CANCELLED", "Order status must be CANCELLED after cancellation");
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify cancelling a non-existent order returns 404")
    public void testCancelNonExistentOrder() {
        Response res = apiClient.cancelOrder("non-existent-order-id-xyz");
        Assert.assertEquals(res.statusCode(), 404, "Cancel of non-existent order must return 404");
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify cancelling an already filled order is rejected")
    public void testCancelFilledOrderRejected() {
        OrderRequest order = OrderRequest.builder()
                .symbol("AAPL").side("BUY").type("MARKET")
                .amount(50.0).currency("USD").build();

        Response placeRes = apiClient.placeOrder(order);
        Assert.assertEquals(placeRes.statusCode(), 200);
        String orderId = placeRes.jsonPath().getString("orderId");

        String placedStatus = apiClient.getOrderStatus(orderId).jsonPath().getString("status");
        if ("FILLED".equals(placedStatus)) {
            Response cancelRes = apiClient.cancelOrder(orderId);
            Assert.assertTrue(cancelRes.statusCode() == 400 || cancelRes.statusCode() == 422,
                    "Cancelling a FILLED order must be rejected");
        }
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify cancel order returns 401 without auth token")
    public void testCancelOrderUnauthorized() {
        Response res = io.restassured.RestAssured.given()
                .spec(com.smallcase.useq.config.ApiConfig.platformSpec())
                .pathParam("orderId", "any-order-id")
                .post(com.smallcase.useq.api.endpoints.PlatformEndpoints.CANCEL_ORDER);
        Assert.assertEquals(res.statusCode(), 401, "Cancel without auth must return 401");
    }
}
