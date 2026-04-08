package com.smallcase.useq.ui.payments;

import com.smallcase.useq.pages.payments.AddFundsPage;
import com.smallcase.useq.ui.BaseUiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Add Funds")
public class AddFundsTest extends BaseUiTest {

    private AddFundsPage addFundsPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        addFundsPage = new AddFundsPage(page);
    }

    @Test(groups = {"smoke", "add-funds", "payments", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify successful outward remittance (Add Funds) with supported bank — U-01")
    public void testAddFundsSuccess() {
        // TODO: Login as U-01, navigate to Add Funds
        Assert.assertTrue(addFundsPage.isAddFundsVisible());

        addFundsPage.enterAmount("50000");
        Assert.assertNotNull(addFundsPage.getFxRate(), "FX rate should be displayed");
        Assert.assertNotNull(addFundsPage.getUsdReceivable(), "USD receivable should be shown");

        addFundsPage.clickContinue();
        Assert.assertTrue(addFundsPage.isPaymentOptionsVisible(), "Payment options should appear");
        // Complete payment flow via mock
        // Assert success
    }

    @Test(groups = {"add-funds", "payments", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify Add Funds failure handling — GlomoPay payment decline")
    public void testAddFundsFailure() {
        // TODO: Login as U-01, trigger GlomoPay failure mock
        addFundsPage.enterAmount("50000");
        addFundsPage.clickContinue();
        // Simulate payment failure
        Assert.assertTrue(addFundsPage.isFailureVisible(),
                "Failure message should be displayed on payment decline");
    }

    @Test(groups = {"add-funds", "payments", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify FX quote displays rate, TCS, GST, and net receivable USD correctly")
    public void testFxQuoteDisplay() {
        // TODO: Login as U-01
        addFundsPage.enterAmount("800000"); // Above 7L threshold to trigger TCS

        Assert.assertNotNull(addFundsPage.getFxRate());
        Assert.assertNotNull(addFundsPage.getTcsAmount(), "TCS should be displayed above threshold");
        Assert.assertNotNull(addFundsPage.getUsdReceivable());
        Assert.assertNotNull(addFundsPage.getTotalDebit());
    }

    @Test(groups = {"add-funds", "payments", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify Add Funds blocked for user with unsupported bank — U-07")
    public void testAddFundsUnsupportedBank() {
        // TODO: Login as U-07 (unsupported bank linked)
        // Verify Add Funds restriction or error handling
    }

    @Test(groups = {"add-funds", "payments", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify Add Funds blocked for user with no bank linked — U-08")
    public void testAddFundsNoBankLinked() {
        // TODO: Login as U-08 (no bank linked)
        // Verify bank linking prerequisite prompt
    }
}
