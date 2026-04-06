package com.smallcase.useq.pages.payments;

import com.microsoft.playwright.Page;
import com.smallcase.useq.utils.WaitUtils;

public class WithdrawFundsPage {

    private final Page page;

    private static final String WITHDRAW_CONTAINER = "[data-testid='withdraw-container']";
    private static final String AMOUNT_INPUT = "[data-testid='withdraw-amount']";
    private static final String AVAILABLE_BALANCE = "[data-testid='available-balance']";
    private static final String MIN_WITHDRAWAL_ERROR = "[data-testid='min-withdrawal-error']";
    private static final String CONFIRM_BTN = "[data-testid='confirm-withdraw-btn']";
    private static final String SUCCESS_MSG = "[data-testid='withdraw-success']";
    private static final String FAILURE_MSG = "[data-testid='withdraw-failure']";
    private static final String INR_RECEIVABLE = "[data-testid='inr-receivable']";

    public WithdrawFundsPage(Page page) {
        this.page = page;
    }

    public boolean isWithdrawVisible() {
        return page.isVisible(WITHDRAW_CONTAINER);
    }

    public WithdrawFundsPage enterAmount(String amount) {
        page.fill(AMOUNT_INPUT, amount);
        return this;
    }

    public String getAvailableBalance() {
        return page.textContent(AVAILABLE_BALANCE);
    }

    public boolean isMinWithdrawalErrorVisible() {
        return page.isVisible(MIN_WITHDRAWAL_ERROR);
    }

    public WithdrawFundsPage clickConfirm() {
        page.click(CONFIRM_BTN);
        WaitUtils.waitForNetworkIdle(page);
        return this;
    }

    public boolean isSuccessVisible() {
        return page.isVisible(SUCCESS_MSG);
    }

    public boolean isFailureVisible() {
        return page.isVisible(FAILURE_MSG);
    }

    public String getInrReceivable() {
        return page.textContent(INR_RECEIVABLE);
    }
}
