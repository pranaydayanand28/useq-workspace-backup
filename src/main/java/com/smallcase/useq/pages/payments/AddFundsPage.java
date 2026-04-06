package com.smallcase.useq.pages.payments;

import com.microsoft.playwright.Page;
import com.smallcase.useq.utils.WaitUtils;

public class AddFundsPage {

    private final Page page;

    private static final String ADD_FUNDS_CONTAINER = "[data-testid='add-funds-container']";
    private static final String AMOUNT_INPUT = "[data-testid='add-funds-amount']";
    private static final String FX_RATE_DISPLAY = "[data-testid='fx-rate-display']";
    private static final String USD_RECEIVABLE = "[data-testid='usd-receivable']";
    private static final String TCS_AMOUNT = "[data-testid='tcs-amount']";
    private static final String GST_AMOUNT = "[data-testid='add-funds-gst']";
    private static final String TOTAL_DEBIT = "[data-testid='total-debit']";
    private static final String CONTINUE_BTN = "[data-testid='add-funds-continue']";
    private static final String PAYMENT_OPTIONS = "[data-testid='payment-options']";
    private static final String SUCCESS_MSG = "[data-testid='add-funds-success']";
    private static final String FAILURE_MSG = "[data-testid='add-funds-failure']";
    private static final String PENDING_MSG = "[data-testid='add-funds-pending']";

    public AddFundsPage(Page page) {
        this.page = page;
    }

    public boolean isAddFundsVisible() {
        return page.isVisible(ADD_FUNDS_CONTAINER);
    }

    public AddFundsPage enterAmount(String amount) {
        page.fill(AMOUNT_INPUT, amount);
        WaitUtils.waitMs(1000);
        return this;
    }

    public String getFxRate() {
        return page.textContent(FX_RATE_DISPLAY);
    }

    public String getUsdReceivable() {
        return page.textContent(USD_RECEIVABLE);
    }

    public String getTcsAmount() {
        return page.textContent(TCS_AMOUNT);
    }

    public String getTotalDebit() {
        return page.textContent(TOTAL_DEBIT);
    }

    public AddFundsPage clickContinue() {
        page.click(CONTINUE_BTN);
        WaitUtils.waitForNetworkIdle(page);
        return this;
    }

    public boolean isPaymentOptionsVisible() {
        return page.isVisible(PAYMENT_OPTIONS);
    }

    public boolean isSuccessVisible() {
        return page.isVisible(SUCCESS_MSG);
    }

    public boolean isFailureVisible() {
        return page.isVisible(FAILURE_MSG);
    }

    public boolean isPendingVisible() {
        return page.isVisible(PENDING_MSG);
    }
}
