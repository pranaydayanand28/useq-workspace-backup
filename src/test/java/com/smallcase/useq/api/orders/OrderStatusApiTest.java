package com.smallcase.useq.api.orders;

import com.smallcase.useq.api.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Order Status API")
public class OrderStatusApiTest extends BaseApiTest {

    @Test(groups = {"api", "orders", "order-lifecycle", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify order status API returns valid status for existing order")
    public void testGetOrderStatus() {
        // TODO: Place an order first, get orderId, then check status
        String orderId = "test-order-id";
        Response res = apiClient.getOrderStatus(orderId);
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("status"));
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify order status API returns 404 for non-existent order")
    public void testGetOrderStatusNotFound() {
        Response res = apiClient.getOrderStatus("non-existent-order-id");
        Assert.assertEquals(res.statusCode(), 404);
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify order status API returns 401 without auth token")
    public void testGetOrderStatusUnauthorized() {
        // TODO: Call API without auth token, verify 401
    }
}
