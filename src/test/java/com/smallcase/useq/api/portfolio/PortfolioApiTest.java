package com.smallcase.useq.api.portfolio;

import com.smallcase.useq.api.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Portfolio API")
public class PortfolioApiTest extends BaseApiTest {

    @Test(groups = {"smoke", "api", "portfolio", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify portfolio API returns holdings, P&L, and total value")
    public void testGetPortfolio() {
        Response res = apiClient.getPortfolio();
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("totalValue"));
        Assert.assertNotNull(res.jsonPath().getString("totalPnl"));
    }

    @Test(groups = {"api", "portfolio", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify portfolio API returns empty state for user with no holdings")
    public void testGetPortfolioEmpty() {
        // TODO: Use auth token for U-05 (no holdings)
        Response res = apiClient.getPortfolio();
        Assert.assertEquals(res.statusCode(), 200);
    }
}
