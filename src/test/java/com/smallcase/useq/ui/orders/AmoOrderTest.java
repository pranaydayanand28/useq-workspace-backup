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

@Feature("AMO Orders")
public class AmoOrderTest extends BaseUiTest {

    private BuyOrderPage buyOrderPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        buyOrderPage = new BuyOrderPage(page);
    }

    @Test(groups = {"amo", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify AMO indicator is shown during off-market hours")
    public void testAmoIndicatorDuringOffHours() {
        // Requires market hours override or testing during off-hours
        buyOrderPage.clickInvest();
        Assert.assertTrue(buyOrderPage.isAmoIndicatorVisible(),
                "AMO indicator should be visible during off-market hours");
    }

    @Test(groups = {"amo", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify Market order type is blocked during off-market hours")
    public void testMarketOrderBlockedOffHours() {
        // Requires market hours override
        buyOrderPage.clickInvest();
        Assert.assertFalse(buyOrderPage.isMarketIndicatorVisible(),
                "Market order type should not be available during off-hours");
    }

    @Test(groups = {"amo", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify AMO buy order places successfully and shows correct status")
    public void testAmoBuyOrderPlacement() {
        // Requires off-market hours
        buyOrderPage.clickInvest();
        buyOrderPage.clickConfirmAmount();
        buyOrderPage.clickInvestNow();
        buyOrderPage.clickGotIt();
        buyOrderPage.clickConfirmOrder();

        String status = buyOrderPage.getOrderStatus();
        Assert.assertNotNull(status, "AMO order status should be displayed");
    }

    @Test(groups = {"amo", "orders", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify Market indicator is shown during regular trading hours")
    public void testMarketIndicatorDuringMarketHours() {
        // Requires market hours active or override
        buyOrderPage.clickInvest();
        Assert.assertTrue(buyOrderPage.isMarketIndicatorVisible(),
                "Market indicator should be visible during market hours");
    }
}
