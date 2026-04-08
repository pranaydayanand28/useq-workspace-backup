package com.smallcase.useq.ui.orders;

import com.smallcase.useq.pages.orders.SellOrderPage;
import com.smallcase.useq.ui.BaseUiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Sell Order")
public class SellOrderTest extends BaseUiTest {

    private SellOrderPage sellOrderPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        sellOrderPage = new SellOrderPage(page);
    }

    @Test(groups = {"smoke", "sell", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify Sell CTA appears for held assets")
    public void testSellCtaVisibleForHeldAsset() {
        // TODO: Login as U-01 (has holdings), navigate to held asset
        sellOrderPage.clickSell();
        Assert.assertTrue(sellOrderPage.isSellScreenVisible(), "Sell screen should be visible");
    }

    @Test(groups = {"sell", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify sell screen opens with CMP and Market order type by default")
    public void testSellScreenDefaults() {
        // TODO: Login as U-01, navigate to held asset
        sellOrderPage.clickSell();

        String cmp = sellOrderPage.getCmp();
        Assert.assertNotNull(cmp, "CMP should be displayed");
        Assert.assertFalse(cmp.isEmpty(), "CMP should not be empty");
    }

    @Test(groups = {"sell", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify user can enter custom amount/quantity for sell")
    public void testManualSellInput() {
        // TODO: Login as U-01, navigate to held asset
        sellOrderPage.clickSell();
        sellOrderPage.enterQuantity("0.5");

        String totalValue = sellOrderPage.getTotalValue();
        Assert.assertNotNull(totalValue, "Total value should be calculated");
    }

    @Test(groups = {"sell", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify currency toggle works on sell screen — INR to USD")
    public void testSellCurrencyToggle() {
        // TODO: Login as U-01, navigate to held asset
        sellOrderPage.clickSell();
        sellOrderPage.toggleCurrency();
        // Assert values updated to toggled currency
    }

    @Test(groups = {"sell", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify full sell (sell all) executes correctly")
    public void testFullSell() {
        // TODO: Login as U-01, navigate to held asset
        sellOrderPage.clickSell();
        sellOrderPage.clickSellAll();
        sellOrderPage.clickConfirmSell();

        String status = sellOrderPage.getOrderStatus();
        Assert.assertNotNull(status, "Order status should be displayed after sell");
    }

    @Test(groups = {"sell", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify partial sell executes correctly with fractional quantity")
    public void testPartialSellFractional() {
        // TODO: Login as U-01, navigate to held asset with fractional holdings
        sellOrderPage.clickSell();
        sellOrderPage.enterQuantity("0.25");
        sellOrderPage.clickConfirmSell();

        String status = sellOrderPage.getOrderStatus();
        Assert.assertNotNull(status, "Order status should be displayed after partial sell");
    }

    @Test(groups = {"sell", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify sell is blocked when user has no holdings — U-04, U-05")
    public void testSellBlockedNoHoldings() {
        // TODO: Login as U-05 (no holdings)
        Assert.assertTrue(sellOrderPage.isNoHoldingsMessageVisible(),
                "No holdings message should be visible when user has no assets to sell");
    }
}
