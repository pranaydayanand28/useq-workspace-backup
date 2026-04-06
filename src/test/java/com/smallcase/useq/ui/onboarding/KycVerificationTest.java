package com.smallcase.useq.ui.onboarding;

import com.smallcase.useq.pages.onboarding.KycPage;
import com.smallcase.useq.ui.BaseUiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("KYC Verification")
public class KycVerificationTest extends BaseUiTest {

    private KycPage kycPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        kycPage = new KycPage(page);
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify DigiLocker PAN and Aadhaar verification success")
    public void testDigiLockerVerificationSuccess() {
        // TODO: Use test DigiLocker credentials for successful verification
        Assert.assertTrue(kycPage.isKycContainerVisible());
        kycPage.clickDigiLocker();
        // Simulate DigiLocker flow
        Assert.assertTrue(kycPage.isSelfieStepVisible(),
                "Selfie step should appear after DigiLocker success");
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify DigiLocker verification failure shows error and retry")
    public void testDigiLockerVerificationFailure() {
        // TODO: Use test credentials that simulate DigiLocker failure
        Assert.assertTrue(kycPage.isKycFailed(), "KYC failure should be shown");
        kycPage.clickRetry();
        Assert.assertTrue(kycPage.isKycContainerVisible(), "Retry should restart KYC flow");
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify Hyperverge selfie verification success")
    public void testSelfieVerificationSuccess() {
        // TODO: Use Hyperverge test mode for successful selfie
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify Hyperverge selfie verification failure shows retry")
    public void testSelfieVerificationFailure() {
        // TODO: Use Hyperverge test mode for failed selfie
    }
}
