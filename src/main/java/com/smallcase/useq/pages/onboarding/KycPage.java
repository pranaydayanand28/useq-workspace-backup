package com.smallcase.useq.pages.onboarding;

import com.microsoft.playwright.Page;
import com.smallcase.useq.utils.WaitUtils;

public class KycPage {

    private final Page page;

    private static final String KYC_CONTAINER = "[data-testid='kyc-container']";
    private static final String DIGILOCKER_BTN = "[data-testid='digilocker-btn']";
    private static final String SELFIE_CONTAINER = "[data-testid='selfie-container']";
    private static final String KYC_SUCCESS = "[data-testid='kyc-success']";
    private static final String KYC_FAILURE = "[data-testid='kyc-failure']";
    private static final String RETRY_BTN = "[data-testid='retry-btn']";

    public KycPage(Page page) {
        this.page = page;
    }

    public boolean isKycContainerVisible() {
        WaitUtils.waitForVisible(page, KYC_CONTAINER);
        return page.isVisible(KYC_CONTAINER);
    }

    public KycPage clickDigiLocker() {
        page.click(DIGILOCKER_BTN);
        WaitUtils.waitForNetworkIdle(page);
        return this;
    }

    public boolean isSelfieStepVisible() {
        return page.isVisible(SELFIE_CONTAINER);
    }

    public boolean isKycSuccessful() {
        return page.isVisible(KYC_SUCCESS);
    }

    public boolean isKycFailed() {
        return page.isVisible(KYC_FAILURE);
    }

    public KycPage clickRetry() {
        page.click(RETRY_BTN);
        return this;
    }
}
