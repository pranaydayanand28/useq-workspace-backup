package com.smallcase.useq.ui.onboarding;

import com.smallcase.useq.pages.onboarding.BankLinkingPage;
import com.smallcase.useq.pages.onboarding.InvestmentProfilePage;
import com.smallcase.useq.pages.onboarding.KycPage;
import com.smallcase.useq.pages.onboarding.LoginPage;
import com.smallcase.useq.ui.BaseUiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Onboarding")
public class FreshUserOnboardingTest extends BaseUiTest {

    private LoginPage loginPage;
    private KycPage kycPage;
    private BankLinkingPage bankLinkingPage;
    private InvestmentProfilePage investmentProfilePage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        loginPage = new LoginPage(page);
        kycPage = new KycPage(page);
        bankLinkingPage = new BankLinkingPage(page);
        investmentProfilePage = new InvestmentProfilePage(page);
    }

    @Test(groups = {"smoke", "onboarding", "regression"})
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify fresh user can complete full onboarding — Case 1: No TT, No USE")
    public void testFreshUserCompleteOnboarding() {
        // Case 1 from onboarding architecture doc:
        // User -> Smallcase -> platformApi -> TT lookup (no record) -> collect email -> USE check -> Launch SDK

        // TODO: Use U-10 test user (not onboarded)
        // Step 1: Login with phone
        // Step 2: Email collection (no TT record)
        // Step 3: KYC via DigiLocker
        // Step 4: Selfie verification via Hyperverge
        // Step 5: Investment profile questionnaire
        // Step 6: Bank account verification via GlomoPay
        // Verify: Account created, user can access trading
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify KYC failure shows retry option and blocks progression")
    public void testKycFailureHandling() {
        // TODO: Use test credentials that simulate DigiLocker failure
        // Verify KYC failure message, retry button, and trading blocked
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify bank linking with supported bank (HDFC/ICICI) succeeds")
    public void testBankLinkingSupportedBank() {
        // TODO: Use U-01 pattern with supported bank
        bankLinkingPage.selectBank("HDFC");
        bankLinkingPage.enterAccountNumber("12345678901234");
        bankLinkingPage.enterIfsc("HDFC0001234");
        bankLinkingPage.clickVerify();

        Assert.assertTrue(bankLinkingPage.isSuccessVisible(),
                "Bank linking should succeed for supported bank");
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify bank linking with unsupported bank shows error — U-07")
    public void testBankLinkingUnsupportedBank() {
        // TODO: Use U-07 pattern (unsupported bank)
        Assert.assertTrue(bankLinkingPage.isUnsupportedBankMessageVisible(),
                "Unsupported bank message should be displayed");
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify investment profile questionnaire can be completed")
    public void testInvestmentProfileCompletion() {
        // TODO: Navigate to profile step in onboarding
        Assert.assertTrue(investmentProfilePage.isProfileFormVisible());

        investmentProfilePage.selectIncomeRange("5-10 Lakhs");
        investmentProfilePage.selectExperience("1-3 years");
        investmentProfilePage.selectRiskTolerance("Moderate");
        investmentProfilePage.submitProfile();

        Assert.assertTrue(investmentProfilePage.isProfileComplete(),
                "Profile should be marked as complete");
    }
}
