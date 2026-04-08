package com.smallcase.useq.ui.onboarding;

import com.smallcase.useq.pages.onboarding.BankLinkingPage;
import com.smallcase.useq.ui.BaseUiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Bank Linking")
public class BankLinkingTest extends BaseUiTest {

    private BankLinkingPage bankLinkingPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        bankLinkingPage = new BankLinkingPage(page);
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify bank linking with HDFC succeeds via GlomoPay")
    public void testBankLinkingHdfc() {
        bankLinkingPage.selectBank("HDFC");
        bankLinkingPage.enterAccountNumber("50100123456789");
        bankLinkingPage.enterIfsc("HDFC0001234");
        bankLinkingPage.clickVerify();
        Assert.assertTrue(bankLinkingPage.isSuccessVisible());
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify bank linking with ICICI succeeds via GlomoPay")
    public void testBankLinkingIcici() {
        bankLinkingPage.selectBank("ICICI");
        bankLinkingPage.enterAccountNumber("012345678901");
        bankLinkingPage.enterIfsc("ICIC0001234");
        bankLinkingPage.clickVerify();
        Assert.assertTrue(bankLinkingPage.isSuccessVisible());
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify unsupported bank shows appropriate error message — U-07")
    public void testUnsupportedBankError() {
        // TODO: Attempt to link an unsupported bank
        Assert.assertTrue(bankLinkingPage.isUnsupportedBankMessageVisible());
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify bank verification failure via GlomoPay shows error")
    public void testBankVerificationFailure() {
        bankLinkingPage.selectBank("HDFC");
        bankLinkingPage.enterAccountNumber("00000000000000");
        bankLinkingPage.enterIfsc("HDFC0000000");
        bankLinkingPage.clickVerify();
        Assert.assertTrue(bankLinkingPage.isErrorVisible(),
                "Error should be shown for failed bank verification");
    }
}
