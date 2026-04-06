package com.smallcase.useq.pages.onboarding;

import com.microsoft.playwright.Page;
import com.smallcase.useq.utils.WaitUtils;

public class BankLinkingPage {

    private final Page page;

    private static final String BANK_SELECT_DROPDOWN = "[data-testid='bank-select']";
    private static final String ACCOUNT_NUMBER_INPUT = "[data-testid='account-number']";
    private static final String IFSC_INPUT = "[data-testid='ifsc-code']";
    private static final String VERIFY_BTN = "[data-testid='verify-bank-btn']";
    private static final String SUCCESS_MSG = "[data-testid='bank-success']";
    private static final String ERROR_MSG = "[data-testid='bank-error']";
    private static final String UNSUPPORTED_BANK_MSG = "[data-testid='unsupported-bank']";

    public BankLinkingPage(Page page) {
        this.page = page;
    }

    public BankLinkingPage selectBank(String bankName) {
        page.click(BANK_SELECT_DROPDOWN);
        page.click("text=" + bankName);
        return this;
    }

    public BankLinkingPage enterAccountNumber(String accountNumber) {
        page.fill(ACCOUNT_NUMBER_INPUT, accountNumber);
        return this;
    }

    public BankLinkingPage enterIfsc(String ifsc) {
        page.fill(IFSC_INPUT, ifsc);
        return this;
    }

    public BankLinkingPage clickVerify() {
        page.click(VERIFY_BTN);
        WaitUtils.waitForNetworkIdle(page);
        return this;
    }

    public boolean isSuccessVisible() {
        return page.isVisible(SUCCESS_MSG);
    }

    public boolean isErrorVisible() {
        return page.isVisible(ERROR_MSG);
    }

    public boolean isUnsupportedBankMessageVisible() {
        return page.isVisible(UNSUPPORTED_BANK_MSG);
    }
}
