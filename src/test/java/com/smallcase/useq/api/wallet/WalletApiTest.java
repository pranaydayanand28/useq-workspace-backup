package com.smallcase.useq.api.wallet;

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

@Feature("Wallet API")
public class WalletApiTest extends BaseApiTest {

    @BeforeClass(alwaysRun = true)
    @Override
    public void setUp() {
        initApiClientForUser("U-01");
    }

    @Test(groups = {"smoke", "api", "wallet", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify wallet balance API returns balance and currency for funded user — US_EQ_BE_WAL_001")
    public void testGetWalletBalance() {
        Response res = apiClient.getWalletBalance();
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("balance"), "balance field must be present");
        Assert.assertNotNull(res.jsonPath().getString("currency"), "currency field must be present");
        Assert.assertEquals(res.jsonPath().getString("currency"), "USD",
                "Wallet currency must be USD");
    }

    @Test(groups = {"api", "wallet", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify wallet balance is non-negative for U-01 (5000 USD)")
    public void testWalletBalanceIsNonNegative() {
        Response res = apiClient.getWalletBalance();
        Assert.assertEquals(res.statusCode(), 200);

        double balance = res.jsonPath().getDouble("balance");
        Assert.assertTrue(balance >= 0, "Wallet balance must be non-negative");
    }

    @Test(groups = {"api", "wallet", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify transaction ID is unique per call — US_EQ_BE_PLAT_001")
    public void testTransactionIdIsUnique() {
        String txnId1 = apiClient.getTransactionId().jsonPath().getString("transactionId");
        String txnId2 = apiClient.getTransactionId().jsonPath().getString("transactionId");

        Assert.assertNotNull(txnId1, "First transaction ID must not be null");
        Assert.assertNotNull(txnId2, "Second transaction ID must not be null");
        Assert.assertNotEquals(txnId1, txnId2, "Each transaction ID call must return a unique value");
    }

    @Test(groups = {"api", "wallet", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify wallet balance is zero for user with no funds (U-04)")
    public void testWalletBalanceZeroForEmptyUser() {
        initApiClientForUser("U-04");
        Response res = apiClient.getWalletBalance();
        Assert.assertEquals(res.statusCode(), 200);

        double balance = res.jsonPath().getDouble("balance");
        Assert.assertEquals(balance, 0.0, "U-04 wallet balance should be zero");
    }

    @Test(groups = {"api", "wallet", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify wallet balance API returns 401 without auth token")
    public void testWalletBalanceUnauthorized() {
        Response res = io.restassured.RestAssured.given()
                .spec(com.smallcase.useq.config.ApiConfig.platformSpec())
                .get(com.smallcase.useq.api.endpoints.PlatformEndpoints.WALLET_BALANCE);
        Assert.assertEquals(res.statusCode(), 401,
                "Wallet balance without auth should return 401");
    }

    @Test(groups = {"api", "wallet", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify wallet balance decreases after a buy order is placed")
    public void testWalletBalanceDecreasesAfterBuy() {
        initApiClientForUser("U-01");
        double balanceBefore = apiClient.getWalletBalance().jsonPath().getDouble("balance");

        OrderRequest order = OrderRequest.builder()
                .symbol("AAPL").side("BUY").type("MARKET")
                .amount(50.0).currency("USD").build();
        Response orderRes = apiClient.placeOrder(order);
        Assert.assertEquals(orderRes.statusCode(), 200);

        double balanceAfter = apiClient.getWalletBalance().jsonPath().getDouble("balance");
        Assert.assertTrue(balanceAfter < balanceBefore,
                "Wallet balance must decrease after a buy order");
    }
}
