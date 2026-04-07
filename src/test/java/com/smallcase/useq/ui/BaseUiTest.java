package com.smallcase.useq.ui;

import com.microsoft.playwright.Page;
import com.smallcase.useq.api.models.TestUser;
import com.smallcase.useq.api.models.TestUserConfig;
import com.smallcase.useq.config.BrowserConfig;
import com.smallcase.useq.config.EnvConfig;
import com.smallcase.useq.pages.onboarding.LoginPage;
import com.smallcase.useq.utils.AllureHelper;
import com.smallcase.useq.utils.TestDataManager;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseUiTest {

    protected Page page;
    private static TestUserConfig userConfig;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        page = BrowserConfig.initBrowser();
        page.navigate(EnvConfig.getInstance().getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            AllureHelper.attachScreenshot(page);
        }
        BrowserConfig.tearDown();
    }

    protected void loginAs(String userId) {
        TestUser user = getTestUser(userId);
        String otp = EnvConfig.getInstance().getTestOtp();
        new LoginPage(page)
                .enterPhone(user.getPhone())
                .clickContinue()
                .enterOtp(otp)
                .clickVerifyOtp();
    }

    protected TestUser getTestUser(String userId) {
        if (userConfig == null) {
            userConfig = TestDataManager.loadTestData("users/test_users.json", TestUserConfig.class);
        }
        TestUser user = userConfig.getUsers().get(userId);
        if (user == null) {
            throw new IllegalArgumentException("Test user not found: " + userId);
        }
        return user;
    }
}
