package com.smallcase.useq.ui.onboarding;

import com.smallcase.useq.ui.BaseUiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;

@Feature("Onboarding")
public class ResumeOnboardingTest extends BaseUiTest {

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify user with TT record but no USE account can resume onboarding — Case 2")
    public void testTtExistsUseNotCreated() {
        // Case 2 from onboarding architecture doc:
        // platformApi -> TT lookup (email A, USE not created) -> USE check (not found) -> Launch SDK with Email A
        // TODO: Login as U-09 (incomplete onboarding)
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify fully onboarded user sees linked account — Case 3")
    public void testFullyOnboardedUserShowsLinkedAccount() {
        // Case 3 from onboarding architecture doc:
        // platformApi -> TT lookup (USE exists, email A) -> USE validate (Active) -> Show linked account
        // TODO: Login as U-01 (fully onboarded)
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify partial onboarding can be resumed based on broker status")
    public void testResumePartialOnboarding() {
        // Edge case: SDK failure -> persist state -> allow resume
        // TODO: Login as U-09, verify resume prompt
    }

    @Test(groups = {"onboarding", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify inactive broker account triggers reactivation flow — U-06")
    public void testInactiveBrokerReactivation() {
        // TODO: Login as U-06 (inactive broker)
        // Verify reactivation flow is triggered
    }
}
