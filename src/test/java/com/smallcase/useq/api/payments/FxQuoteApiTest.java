package com.smallcase.useq.api.payments;

import com.smallcase.useq.api.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("FX Quote API")
public class FxQuoteApiTest extends BaseApiTest {

    @Test(groups = {"api", "payments", "fx-rate", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify FX quote returns valid rate for INR to USD conversion")
    public void testFxQuoteInrToUsd() {
        Response res = apiClient.getFxQuote("100000", "INR");
        Assert.assertEquals(res.statusCode(), 200);

        String fxRate = res.jsonPath().getString("fxRate");
        Assert.assertNotNull(fxRate, "FX rate must be present");

        double rate = Double.parseDouble(fxRate);
        Assert.assertTrue(rate > 0, "FX rate must be positive");
    }

    @Test(groups = {"api", "payments", "fx-rate", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify FX quote rejects invalid currency")
    public void testFxQuoteInvalidCurrency() {
        Response res = apiClient.getFxQuote("100000", "INVALID");
        Assert.assertTrue(res.statusCode() == 400 || res.statusCode() == 422,
                "Invalid currency should be rejected");
    }

    @Test(groups = {"api", "payments", "fx-rate", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify FX quote rejects negative amount")
    public void testFxQuoteNegativeAmount() {
        Response res = apiClient.getFxQuote("-50000", "INR");
        Assert.assertTrue(res.statusCode() == 400 || res.statusCode() == 422,
                "Negative amount should be rejected");
    }

    @Test(groups = {"api", "payments", "fx-rate", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify FX quote rejects zero amount")
    public void testFxQuoteZeroAmount() {
        Response res = apiClient.getFxQuote("0", "INR");
        Assert.assertTrue(res.statusCode() == 400 || res.statusCode() == 422,
                "Zero amount should be rejected");
    }
}
