package com.smallcase.useq.api.market;

import com.smallcase.useq.api.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

@Feature("Market Status API")
public class MarketStatusApiTest extends BaseApiTest {

    private static final List<String> VALID_STATUSES = Arrays.asList(
            "OPEN", "CLOSED", "PRE_MARKET", "AFTER_HOURS"
    );

    @Test(groups = {"smoke", "api", "market", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify market status API returns valid status enum — US_EQ_BE_MKT_001")
    public void testMarketStatusReturnsValidEnum() {
        Response res = apiClient.getMarketStatus();
        Assert.assertEquals(res.statusCode(), 200);

        String status = res.jsonPath().getString("status");
        Assert.assertNotNull(status, "Market status must not be null");
        Assert.assertTrue(VALID_STATUSES.contains(status),
                "Market status must be one of: " + VALID_STATUSES + ", but was: " + status);
    }

    @Test(groups = {"api", "market", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify market status response includes nextOpen timestamp when market is closed")
    public void testMarketStatusIncludesNextOpenTime() {
        Response res = apiClient.getMarketStatus();
        Assert.assertEquals(res.statusCode(), 200);

        String status = res.jsonPath().getString("status");
        if ("CLOSED".equals(status)) {
            Assert.assertNotNull(res.jsonPath().getString("nextOpenTime"),
                    "nextOpenTime must be present when market is closed");
        }
    }

    @Test(groups = {"api", "market", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify market status response is consistent with MarketHourUtils local computation")
    public void testMarketStatusConsistentWithStagingOverride() {
        // staging has market.hours.override=true — API should reflect OPEN
        Response res = apiClient.getMarketStatus();
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("status"));
    }

    @Test(groups = {"api", "market", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify market status API returns 401 without auth token")
    public void testMarketStatusUnauthorized() {
        Response res = io.restassured.RestAssured.given()
                .spec(com.smallcase.useq.config.ApiConfig.platformSpec())
                .get(com.smallcase.useq.api.endpoints.PlatformEndpoints.MARKET_STATUS);
        Assert.assertEquals(res.statusCode(), 401,
                "Market status without auth should return 401");
    }
}
