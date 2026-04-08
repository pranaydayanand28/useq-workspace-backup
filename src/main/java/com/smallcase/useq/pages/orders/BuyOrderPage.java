package com.smallcase.useq.pages.orders;

import com.microsoft.playwright.Page;
import com.smallcase.useq.utils.WaitUtils;

public class BuyOrderPage {

    private final Page page;

    private static final String INVEST_CTA = "[data-testid='invest-cta']";
    private static final String ORDER_MODAL = "[data-testid='order-modal']";
    private static final String AMOUNT_INPUT = "[data-testid='amount-input']";
    private static final String QUANTITY_INPUT = "[data-testid='quantity-input']";
    private static final String CURRENCY_TOGGLE = "[data-testid='currency-toggle']";
    private static final String CURRENCY_LABEL = "[data-testid='currency-label']";
    private static final String CONFIRM_AMOUNT_BTN = "[data-testid='confirm-amount-btn']";
    private static final String INVEST_NOW_BTN = "[data-testid='invest-now-btn']";
    private static final String CONFIRM_ORDER_BTN = "[data-testid='confirm-order-btn']";
    private static final String EDIT_BTN = "[data-testid='edit-btn']";
    private static final String GOT_IT_BTN = "[data-testid='got-it-btn']";
    private static final String ORDER_STATUS = "[data-testid='order-status']";
    private static final String EXCHANGE_RATE_INFO = "[data-testid='exchange-rate-info']";
    private static final String AMO_INDICATOR = "[data-testid='amo-indicator']";
    private static final String MARKET_INDICATOR = "[data-testid='market-indicator']";
    private static final String MIA_ERROR = "[data-testid='mia-error']";
    private static final String INSUFFICIENT_FUNDS = "[data-testid='insufficient-funds']";
    private static final String ADD_FUNDS_BTN = "[data-testid='add-funds-btn']";
    private static final String CONSTITUENTS_LIST = "[data-testid='constituents-list']";
    private static final String EXIT_CTA = "[data-testid='exit-cta']";

    public BuyOrderPage(Page page) {
        this.page = page;
    }

    public BuyOrderPage clickInvest() {
        WaitUtils.waitForVisible(page, INVEST_CTA);
        page.click(INVEST_CTA);
        WaitUtils.waitForVisible(page, ORDER_MODAL);
        return this;
    }

    public boolean isOrderModalVisible() {
        return page.isVisible(ORDER_MODAL);
    }

    public boolean isExitCtaVisible() {
        return page.isVisible(EXIT_CTA);
    }

    public BuyOrderPage enterAmount(String amount) {
        page.fill(AMOUNT_INPUT, amount);
        return this;
    }

    public BuyOrderPage enterQuantity(String quantity) {
        page.fill(QUANTITY_INPUT, quantity);
        return this;
    }

    public BuyOrderPage toggleCurrency() {
        page.click(CURRENCY_TOGGLE);
        return this;
    }

    public String getCurrentCurrency() {
        return page.textContent(CURRENCY_LABEL);
    }

    public BuyOrderPage clickConfirmAmount() {
        page.click(CONFIRM_AMOUNT_BTN);
        WaitUtils.waitForNetworkIdle(page);
        return this;
    }

    public boolean isConfirmAmountEnabled() {
        return page.isEnabled(CONFIRM_AMOUNT_BTN);
    }

    public BuyOrderPage clickEdit() {
        page.click(EDIT_BTN);
        return this;
    }

    public BuyOrderPage clickInvestNow() {
        page.click(INVEST_NOW_BTN);
        WaitUtils.waitForNetworkIdle(page);
        return this;
    }

    public BuyOrderPage clickGotIt() {
        page.click(GOT_IT_BTN);
        return this;
    }

    public BuyOrderPage clickConfirmOrder() {
        page.click(CONFIRM_ORDER_BTN);
        WaitUtils.waitForNetworkIdle(page);
        return this;
    }

    public String getOrderStatus() {
        WaitUtils.waitForVisible(page, ORDER_STATUS);
        return page.textContent(ORDER_STATUS);
    }

    public boolean isExchangeRateInfoVisible() {
        return page.isVisible(EXCHANGE_RATE_INFO);
    }

    public boolean isAmoIndicatorVisible() {
        return page.isVisible(AMO_INDICATOR);
    }

    public boolean isMarketIndicatorVisible() {
        return page.isVisible(MARKET_INDICATOR);
    }

    public boolean isMiaErrorVisible() {
        return page.isVisible(MIA_ERROR);
    }

    public boolean isInsufficientFundsVisible() {
        return page.isVisible(INSUFFICIENT_FUNDS);
    }

    public BuyOrderPage clickAddFunds() {
        page.click(ADD_FUNDS_BTN);
        WaitUtils.waitForNetworkIdle(page);
        return this;
    }

    public boolean isConstituentsListVisible() {
        return page.isVisible(CONSTITUENTS_LIST);
    }
}
