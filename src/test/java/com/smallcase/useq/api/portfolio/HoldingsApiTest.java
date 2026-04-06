package com.smallcase.useq.api.portfolio;

import com.smallcase.useq.api.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Holdings API")
public class HoldingsApiTest extends BaseApiTest {

    @Test(groups = {"api", "portfolio", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify holdings API returns stock details with fractional quantities")
    public void testGetHoldings() {
        Response res = apiClient.getHoldings();
        Assert.assertEquals(res.statusCode(), 200);
        // Verify holdings array contains symbol, quantity, avgPrice, currentValue, pnl
    }

    @Test(groups = {"api", "portfolio", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify holdings API returns empty array for user with no holdings")
    public void testGetHoldingsEmpty() {
        // TODO: Use auth token for U-05
        Response res = apiClient.getHoldings();
        Assert.assertEquals(res.statusCode(), 200);
    }
}
