package com.smallcase.useq.api.orders;

import com.smallcase.useq.api.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Order Validation API")
public class OrderValidationApiTest extends BaseApiTest {

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify market status API returns correct open/closed state")
    public void testMarketStatusApi() {
        Response res = apiClient.getMarketStatus();
        Assert.assertEquals(res.statusCode(), 200);
        String status = res.jsonPath().getString("status");
        Assert.assertTrue(status.equals("OPEN") || status.equals("CLOSED") || status.equals("PRE_MARKET") || status.equals("AFTER_HOURS"),
                "Market status should be a valid value");
    }

    @Test(groups = {"api", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify wallet balance API returns current USD balance")
    public void testWalletBalanceApi() {
        Response res = apiClient.getWalletBalance();
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("balance"));
        Assert.assertNotNull(res.jsonPath().getString("currency"));
    }
}
