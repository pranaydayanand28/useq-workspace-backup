package com.smallcase.useq.api.payments;

import com.smallcase.useq.api.BaseApiTest;
import com.smallcase.useq.utils.TestDataManager;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Map;

@Feature("Withdrawal API")
public class WithdrawalApiTest extends BaseApiTest {

    private Map<String, Object> remittanceData;

    @BeforeClass(alwaysRun = true)
    @Override
    public void setUp() {
        initApiClientForUser("U-01");
        remittanceData = TestDataManager.loadTestDataAsMap("payments/remittance_data.json");
    }

    @Test(groups = {"api", "payments", "withdraw", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify inward remittance (withdrawal) initiation returns 200 with valid response — US_EQ_BE_WITH_001")
    public void testInitiateWithdrawal() {
        @SuppressWarnings("unchecked")
        Map<String, Object> scenario = (Map<String, Object>) remittanceData.get("withdrawalHappyPath");
        double amount = ((Number) scenario.get("amountUsd")).doubleValue();

        Response res = apiClient.withdrawFunds(amount);
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("transactionId"),
                "transactionId must be present in withdrawal response");
        Assert.assertNotNull(res.jsonPath().getString("status"),
                "status must be present in withdrawal response");
    }

    @Test(groups = {"api", "payments", "withdraw", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify withdrawal rejected when amount exceeds available wallet balance")
    public void testWithdrawalExceedsBalance() {
        @SuppressWarnings("unchecked")
        Map<String, Object> scenario = (Map<String, Object>) remittanceData.get("withdrawalExceedsBalance");
        double amount = ((Number) scenario.get("amountUsd")).doubleValue();

        Response res = apiClient.withdrawFunds(amount);
        Assert.assertTrue(res.statusCode() == 400 || res.statusCode() == 422,
                "Withdrawal exceeding balance must be rejected with 400 or 422");
    }

    @Test(groups = {"api", "payments", "withdraw", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify withdrawal rejected below minimum withdrawal amount (0.01 USD)")
    public void testWithdrawalBelowMinimum() {
        Response res = apiClient.withdrawFunds(0.001);
        Assert.assertTrue(res.statusCode() == 400 || res.statusCode() == 422,
                "Withdrawal below minimum amount must be rejected");
    }

    @Test(groups = {"api", "payments", "withdraw", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify withdrawal rejected with zero amount")
    public void testWithdrawalZeroAmount() {
        Response res = apiClient.withdrawFunds(0.0);
        Assert.assertTrue(res.statusCode() == 400 || res.statusCode() == 422,
                "Zero withdrawal must be rejected");
    }

    @Test(groups = {"api", "payments", "withdraw", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify withdrawal rejected for user with zero wallet balance (U-03)")
    public void testWithdrawalWithZeroBalance() {
        initApiClientForUser("U-03");
        Response res = apiClient.withdrawFunds(100.0);
        Assert.assertTrue(res.statusCode() == 400 || res.statusCode() == 422,
                "Withdrawal for zero-balance user must be rejected");
    }

    @Test(groups = {"api", "payments", "withdraw", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify withdrawal API returns 401 without auth token")
    public void testWithdrawalUnauthorized() {
        Response res = io.restassured.RestAssured.given()
                .spec(com.smallcase.useq.config.ApiConfig.platformSpec())
                .body("{\"amount\": 100.0, \"currency\": \"USD\"}")
                .post(com.smallcase.useq.api.endpoints.PlatformEndpoints.WITHDRAW_FUNDS);
        Assert.assertEquals(res.statusCode(), 401, "Withdrawal without auth must return 401");
    }
}
