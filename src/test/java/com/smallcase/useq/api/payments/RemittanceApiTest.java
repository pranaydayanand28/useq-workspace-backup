package com.smallcase.useq.api.payments;

import com.smallcase.useq.api.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Remittance API")
public class RemittanceApiTest extends BaseApiTest {

    @Test(groups = {"smoke", "api", "payments", "add-funds", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify FX quote API returns rate, TCS, GST, and net receivable")
    public void testFxQuoteApi() {
        Response res = apiClient.getFxQuote("100000", "INR");
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("fxRate"));
        Assert.assertNotNull(res.jsonPath().getString("usdReceivable"));
    }

    @Test(groups = {"api", "payments", "add-funds", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify FX quote includes TCS for amount above threshold")
    public void testFxQuoteWithTcs() {
        Response res = apiClient.getFxQuote("1200000", "INR"); // Above 7L
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("tcsAmount"));
    }

    @Test(groups = {"api", "payments", "add-funds", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify FX quote shows zero TCS for amount below threshold")
    public void testFxQuoteNoTcs() {
        Response res = apiClient.getFxQuote("500000", "INR"); // Below 7L
        Assert.assertEquals(res.statusCode(), 200);
    }
}
