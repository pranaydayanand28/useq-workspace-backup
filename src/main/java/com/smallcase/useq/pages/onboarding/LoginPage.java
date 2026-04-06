package com.smallcase.useq.pages.onboarding;

import com.microsoft.playwright.Page;
import com.smallcase.useq.utils.WaitUtils;

public class LoginPage {

    private final Page page;

    // Selectors
    private static final String PHONE_INPUT = "[data-testid='phone-input']";
    private static final String OTP_INPUT = "[data-testid='otp-input']";
    private static final String CONTINUE_BTN = "[data-testid='continue-btn']";
    private static final String VERIFY_OTP_BTN = "[data-testid='verify-otp-btn']";
    private static final String ERROR_MSG = "[data-testid='error-message']";

    public LoginPage(Page page) {
        this.page = page;
    }

    public LoginPage enterPhone(String phone) {
        WaitUtils.waitForVisible(page, PHONE_INPUT);
        page.fill(PHONE_INPUT, phone);
        return this;
    }

    public LoginPage clickContinue() {
        page.click(CONTINUE_BTN);
        return this;
    }

    public LoginPage enterOtp(String otp) {
        WaitUtils.waitForVisible(page, OTP_INPUT);
        page.fill(OTP_INPUT, otp);
        return this;
    }

    public void clickVerifyOtp() {
        page.click(VERIFY_OTP_BTN);
        WaitUtils.waitForNetworkIdle(page);
    }

    public boolean isErrorVisible() {
        return page.isVisible(ERROR_MSG);
    }

    public String getErrorMessage() {
        return page.textContent(ERROR_MSG);
    }
}
