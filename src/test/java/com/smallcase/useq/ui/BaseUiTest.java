package com.smallcase.useq.ui;

import com.microsoft.playwright.Page;
import com.smallcase.useq.config.BrowserConfig;
import com.smallcase.useq.config.EnvConfig;
import com.smallcase.useq.utils.AllureHelper;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseUiTest {

    protected Page page;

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
}
