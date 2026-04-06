package com.smallcase.useq.ui.orders;

import com.smallcase.useq.pages.orders.BuyOrderPage;
import com.smallcase.useq.ui.BaseUiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Buy Order")
public class BuyOrderTest extends BaseUiTest {

    private BuyOrderPage buyOrderPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        buyOrderPage = new BuyOrderPage(page);
    }

    @Test(groups = {"smoke", "buy", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that user can buy a stock for the first time with sufficient funds — US_EQ_BP_001")
    public void testFirstTimeBuyWithSufficientFunds() {
        // TODO: Login as U-01 (fully onboarded, sufficient funds)
        buyOrderPage.clickInvest();
        Assert.assertTrue(buyOrderPage.isOrderModalVisible(), "Order modal should be visible");

        buyOrderPage.clickConfirmAmount();
        Assert.assertTrue(buyOrderPage.isConstituentsListVisible(), "Constituents list should be visible");

        buyOrderPage.clickInvestNow();
        Assert.assertTrue(buyOrderPage.isExchangeRateInfoVisible(), "Exchange rate info should be displayed");

        buyOrderPage.clickGotIt();
        buyOrderPage.clickConfirmOrder();

        String status = buyOrderPage.getOrderStatus();
        Assert.assertTrue(status.toLowerCase().contains("filled") || status.toLowerCase().contains("placed"),
                "Order status should be filled or placed");
    }

    @Test(groups = {"buy", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify buy flow with insufficient funds redirects to Add Funds — US_EQ_BP_002")
    public void testBuyWithInsufficientFunds() {
        // TODO: Login as U-03 (fully onboarded, zero/insufficient funds)
        buyOrderPage.clickInvest();
        buyOrderPage.clickConfirmAmount();

        Assert.assertTrue(buyOrderPage.isInsufficientFundsVisible(),
                "Insufficient funds message should be displayed");

        buyOrderPage.clickAddFunds();
        // Verify redirect to Add Funds flow
    }

    @Test(groups = {"buy", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify error is thrown when user enters amount less than MIA — US_EQ_BP_003")
    public void testBuyBelowMinimumInvestmentAmount() {
        // TODO: Login as U-01
        buyOrderPage.clickInvest();
        buyOrderPage.enterAmount("0.01");

        Assert.assertTrue(buyOrderPage.isMiaErrorVisible(), "MIA error should be displayed");
        Assert.assertFalse(buyOrderPage.isConfirmAmountEnabled(), "Confirm button should be disabled");
    }

    @Test(groups = {"buy", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify user can edit investment amount using Edit button — US_EQ_BP_004")
    public void testEditInvestmentAmount() {
        // TODO: Login as U-01
        buyOrderPage.clickInvest();
        buyOrderPage.clickConfirmAmount();
        buyOrderPage.clickEdit();

        // After clicking edit, amount input should be editable again
        buyOrderPage.enterAmount("500");
        Assert.assertTrue(buyOrderPage.isConfirmAmountEnabled(), "Confirm button should be enabled after edit");
    }

    @Test(groups = {"buy", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify default currency is USD with $ symbol on order input screen")
    public void testDefaultCurrencyIsUsd() {
        // TODO: Login as U-01
        buyOrderPage.clickInvest();
        String currency = buyOrderPage.getCurrentCurrency();
        Assert.assertTrue(currency.contains("USD") || currency.contains("$"),
                "Default currency should be USD");
    }

    @Test(groups = {"buy", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify currency toggle switches between INR and USD")
    public void testCurrencyToggle() {
        // TODO: Login as U-01
        buyOrderPage.clickInvest();

        String initialCurrency = buyOrderPage.getCurrentCurrency();
        buyOrderPage.toggleCurrency();
        String toggledCurrency = buyOrderPage.getCurrentCurrency();

        Assert.assertNotEquals(initialCurrency, toggledCurrency, "Currency should change after toggle");
    }

    @Test(groups = {"smoke", "buy", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify non-logged-in user is redirected to login before buy flow")
    public void testNonLoggedInUserRedirectedToLogin() {
        // TODO: Navigate to asset page without login
        buyOrderPage.clickInvest();
        // Assert login page/modal appears
    }

    @Test(groups = {"buy", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify non-onboarded user triggers onboarding SDK on buy attempt")
    public void testNonOnboardedUserTriggersOnboarding() {
        // TODO: Login as U-10 (not onboarded)
        buyOrderPage.clickInvest();
        // Assert onboarding SDK launches
    }

    @Test(groups = {"buy", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify Exit CTA is visible when user already holds the asset")
    public void testExitCtaVisibleForHeldAsset() {
        // TODO: Login as U-01 (has holdings)
        // Navigate to a held asset page
        buyOrderPage.clickInvest();
        Assert.assertTrue(buyOrderPage.isExitCtaVisible(), "Exit CTA should be visible for held assets");
    }

    @Test(groups = {"amo", "buy", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify AMO indicator is shown when market is closed")
    public void testAmoIndicatorWhenMarketClosed() {
        // TODO: Login as U-01, ensure market is closed or override
        buyOrderPage.clickInvest();
        Assert.assertTrue(buyOrderPage.isAmoIndicatorVisible(),
                "AMO indicator should be visible when market is closed");
    }
}
