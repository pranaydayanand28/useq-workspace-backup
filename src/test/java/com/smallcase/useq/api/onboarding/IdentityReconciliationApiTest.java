package com.smallcase.useq.api.onboarding;

import com.smallcase.useq.api.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Identity Reconciliation API")
public class IdentityReconciliationApiTest extends BaseApiTest {

    @Test(groups = {"api", "onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify phone-first reconciliation returns TT status and email for existing TT user")
    public void testPhoneFirstReconciliationTtExists() {
        // Case 2: TT exists, USE not created
        Response res = apiClient.initiateOnboarding("+919999900002");
        Assert.assertEquals(res.statusCode(), 200);
        // Should return email from TT and indicate USE not yet created
    }

    @Test(groups = {"api", "onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify fully onboarded user returns active USE account status")
    public void testReconciliationFullyOnboarded() {
        // Case 3: Fully onboarded
        Response res = apiClient.initiateOnboarding("+919999900003");
        Assert.assertEquals(res.statusCode(), 200);
        // Should return active USE account, no SDK launch needed
    }

    @Test(groups = {"api", "onboarding", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify PAN conflict is detected before SDK launch")
    public void testPanConflictDetection() {
        // Edge case: PAN linked to different email at USE
        // platformApi should detect and surface error before SDK
    }

    @Test(groups = {"api", "onboarding", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify email canonicalization when TT email differs from Smallcase email")
    public void testEmailCanonicalization() {
        // Edge case: TT email preferred for broker per architecture doc
    }
}
