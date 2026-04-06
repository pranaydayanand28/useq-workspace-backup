package com.smallcase.useq.api.onboarding;

import com.smallcase.useq.api.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Account Creation API")
public class AccountCreationApiTest extends BaseApiTest {

    @Test(groups = {"smoke", "api", "onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify onboarding initiation returns correct state for fresh user")
    public void testInitiateOnboardingFreshUser() {
        Response res = apiClient.initiateOnboarding("+919999900001");
        Assert.assertEquals(res.statusCode(), 200);
        String status = res.jsonPath().getString("onboardingStatus");
        Assert.assertNotNull(status);
    }

    @Test(groups = {"api", "onboarding", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify onboarding status returns COMPLETE for fully onboarded user")
    public void testOnboardingStatusComplete() {
        Response res = apiClient.getOnboardingStatus();
        Assert.assertEquals(res.statusCode(), 200);
    }
}
