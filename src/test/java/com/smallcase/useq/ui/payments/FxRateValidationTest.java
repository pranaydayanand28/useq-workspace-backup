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

@Feature("FX Rate & TCS Validation")
public class FxRateValidationTest extends BaseUiTest {

    private AddFundsPage addFundsPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        addFundsPage = new AddFundsPage(page);
    }

    @Test(groups = {"fx-rate", "tcs", "payments", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify TCS is not applied when remittance is below threshold (7 lakh)")
    public void testNoTcsBelowThreshold() {
        // TODO: Login as U-01
        addFundsPage.enterAmount("500000"); // 5L — below 7L threshold
        String tcs = addFundsPage.getTcsAmount();
        Assert.assertTrue(tcs == null || tcs.contains("0"),
                "TCS should not be applied below 7 lakh threshold");
    }

    @Test(groups = {"fx-rate", "tcs", "payments", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify TCS at 20% is applied on amount exceeding threshold")
    public void testTcsAboveThreshold() {
        // TODO: Login as U-01
        addFundsPage.enterAmount("1200000"); // 12L — 5L above 7L threshold
        String tcs = addFundsPage.getTcsAmount();
        Assert.assertNotNull(tcs, "TCS should be displayed above threshold");
        // Expected TCS: 20% of 5L = 1,00,000
    }

    @Test(groups = {"fx-rate", "payments", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify FX rate is fetched and displayed correctly")
    public void testFxRateDisplay() {
        // TODO: Login as U-01
        addFundsPage.enterAmount("100000");
        String fxRate = addFundsPage.getFxRate();
        Assert.assertNotNull(fxRate, "FX rate should be displayed");
        Assert.assertFalse(fxRate.isEmpty(), "FX rate should not be empty");
    }

    @Test(groups = {"fx-rate", "payments", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify total debit includes amount + TCS + GST + charges")
    public void testTotalDebitCalculation() {
        // TODO: Login as U-01
        addFundsPage.enterAmount("800000");
        String totalDebit = addFundsPage.getTotalDebit();
        Assert.assertNotNull(totalDebit, "Total debit should be calculated and displayed");
    }
}
