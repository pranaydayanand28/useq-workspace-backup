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

@Feature("SMT Buy")
public class SmtBuyTest extends BaseUiTest {

    private BuyOrderPage buyOrderPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        buyOrderPage = new BuyOrderPage(page);
    }

    @Test(groups = {"smoke", "smt", "basket", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify first-time smallcase buy with sufficient funds shows constituents and executes")
    public void testSmtFirstTimeBuy() {
        // TODO: Login as U-01, navigate to a smallcase profile page
        buyOrderPage.clickInvest();
        Assert.assertTrue(buyOrderPage.isOrderModalVisible());

        buyOrderPage.clickConfirmAmount();
        Assert.assertTrue(buyOrderPage.isConstituentsListVisible(),
                "Constituents and their weightage should be displayed");

        buyOrderPage.clickInvestNow();
        buyOrderPage.clickGotIt();
        buyOrderPage.clickConfirmOrder();

        String status = buyOrderPage.getOrderStatus();
        Assert.assertNotNull(status, "Order status should be displayed");
    }

    @Test(groups = {"smt", "basket", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify Invest More flow for an already invested smallcase")
    public void testSmtInvestMore() {
        // TODO: Login as U-01, navigate to an already invested smallcase
        // Click Invest More, verify order modal with default amount
    }

    @Test(groups = {"smt", "basket", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify partial exit from a smallcase")
    public void testSmtPartialExit() {
        // TODO: Login as U-01, navigate to invested smallcase, initiate partial exit
    }

    @Test(groups = {"smt", "basket", "orders", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify full exit from a smallcase")
    public void testSmtFullExit() {
        // TODO: Login as U-01, navigate to invested smallcase, initiate full exit
    }
}
