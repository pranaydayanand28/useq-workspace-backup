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

import java.util.List;

@Feature("Order History API")
public class OrderHistoryApiTest extends BaseApiTest {

    @BeforeClass(alwaysRun = true)
    @Override
    public void setUp() {
        initApiClientForUser("U-01");
    }

    @Test(groups = {"smoke", "api", "orders", "order-lifecycle", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify order history returns a list with valid order fields — US_EQ_BE_HIST_001")
    public void testGetOrderHistoryReturnsOrders() {
        Response res = apiClient.getOrderHistory();
        Assert.assertEquals(res.statusCode(), 200);

        List<?> orders = res.jsonPath().getList("orders");
        Assert.assertNotNull(orders, "orders list must be present in response");
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify each order in history contains required fields")
    public void testOrderHistoryFieldsPresent() {
        Response res = apiClient.getOrderHistory();
        Assert.assertEquals(res.statusCode(), 200);

        List<?> orders = res.jsonPath().getList("orders");
        if (!orders.isEmpty()) {
            Assert.assertNotNull(res.jsonPath().getString("orders[0].orderId"));
            Assert.assertNotNull(res.jsonPath().getString("orders[0].status"));
            Assert.assertNotNull(res.jsonPath().getString("orders[0].symbol"));
            Assert.assertNotNull(res.jsonPath().getString("orders[0].side"));
        }
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify order history reflects newly placed order")
    public void testNewOrderAppearsInHistory() {
        OrderRequest order = OrderRequest.builder()
                .symbol("MSFT").side("BUY").type("MARKET")
                .amount(50.0).currency("USD").build();

        Response placeRes = apiClient.placeOrder(order);
        Assert.assertEquals(placeRes.statusCode(), 200);
        String orderId = placeRes.jsonPath().getString("orderId");

        Response historyRes = apiClient.getOrderHistory();
        Assert.assertEquals(historyRes.statusCode(), 200);

        String historyJson = historyRes.asString();
        Assert.assertTrue(historyJson.contains(orderId),
                "Newly placed orderId must appear in order history");
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify order history is empty for user with no prior orders (U-05)")
    public void testOrderHistoryEmptyForNewUser() {
        initApiClientForUser("U-05");
        Response res = apiClient.getOrderHistory();
        Assert.assertEquals(res.statusCode(), 200);

        List<?> orders = res.jsonPath().getList("orders");
        Assert.assertNotNull(orders);
        Assert.assertEquals(orders.size(), 0, "U-05 with no orders should have empty history");
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify order history API returns 401 without auth token")
    public void testOrderHistoryUnauthorized() {
        Response res = io.restassured.RestAssured.given()
                .spec(com.smallcase.useq.config.ApiConfig.platformSpec())
                .get(com.smallcase.useq.api.endpoints.PlatformEndpoints.ORDER_HISTORY);
        Assert.assertEquals(res.statusCode(), 401, "Order history without auth must return 401");
    }
}
