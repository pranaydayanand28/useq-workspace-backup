package com.smallcase.useq.ui.payments;

import com.smallcase.useq.pages.payments.WithdrawFundsPage;
import com.smallcase.useq.ui.BaseUiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Withdraw Funds")
public class WithdrawFundsTest extends BaseUiTest {

    private WithdrawFundsPage withdrawPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        withdrawPage = new WithdrawFundsPage(page);
    }

    @Test(groups = {"withdraw", "payments", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify successful fund withdrawal (inward remittance) — U-01")
    public void testWithdrawFundsSuccess() {
        // TODO: Login as U-01 (has wallet balance)
        Assert.assertTrue(withdrawPage.isWithdrawVisible());
        withdrawPage.enterAmount("100");
        withdrawPage.clickConfirm();
        Assert.assertTrue(withdrawPage.isSuccessVisible(),
                "Withdrawal success message should be displayed");
    }

    @Test(groups = {"withdraw", "payments", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify withdrawal failure handling")
    public void testWithdrawFundsFailure() {
        // TODO: Login as U-01, trigger VT/GlomoPay withdrawal failure mock
        withdrawPage.enterAmount("100");
        withdrawPage.clickConfirm();
        Assert.assertTrue(withdrawPage.isFailureVisible(),
                "Withdrawal failure message should be displayed");
    }

    @Test(groups = {"withdraw", "payments", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify withdrawal blocked when insufficient USD balance — U-03")
    public void testWithdrawInsufficientBalance() {
        // TODO: Login as U-03 (zero/insufficient funds)
        withdrawPage.enterAmount("10000");
        // Verify error or balance check prevents withdrawal
    }

    @Test(groups = {"withdraw", "payments", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify INR receivable amount is displayed during withdrawal")
    public void testInrReceivableDisplay() {
        // TODO: Login as U-01
        withdrawPage.enterAmount("100");
        Assert.assertNotNull(withdrawPage.getInrReceivable(),
                "INR receivable amount should be shown");
    }
}
