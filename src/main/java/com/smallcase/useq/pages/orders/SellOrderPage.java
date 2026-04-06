package com.smallcase.useq.pages.orders;

import com.microsoft.playwright.Page;
import com.smallcase.useq.utils.WaitUtils;

public class SellOrderPage {

    private final Page page;

    private static final String SELL_CTA = "[data-testid='sell-cta']";
    private static final String SELL_SCREEN = "[data-testid='sell-screen']";
    private static final String AMOUNT_INPUT = "[data-testid='sell-amount-input']";
    private static final String QUANTITY_INPUT = "[data-testid='sell-quantity-input']";
    private static final String CMP_DISPLAY = "[data-testid='cmp-display']";
    private static final String ORDER_TYPE_SELECT = "[data-testid='order-type-select']";
    private static final String CURRENCY_TOGGLE = "[data-testid='sell-currency-toggle']";
    private static final String SELL_ALL_BTN = "[data-testid='sell-all-btn']";
    private static final String CONFIRM_SELL_BTN = "[data-testid='confirm-sell-btn']";
    private static final String ORDER_STATUS = "[data-testid='sell-order-status']";
    private static final String TOTAL_VALUE = "[data-testid='sell-total-value']";
    private static final String ERROR_MSG = "[data-testid='sell-error']";
    private static final String NO_HOLDINGS_MSG = "[data-testid='no-holdings-sell']";

    public SellOrderPage(Page page) {
        this.page = page;
    }

    public SellOrderPage clickSell() {
        WaitUtils.waitForVisible(page, SELL_CTA);
        page.click(SELL_CTA);
        WaitUtils.waitForVisible(page, SELL_SCREEN);
        return this;
    }

    public boolean isSellScreenVisible() {
        return page.isVisible(SELL_SCREEN);
    }

    public String getCmp() {
        return page.textContent(CMP_DISPLAY);
    }

    public String getDefaultOrderType() {
        return page.inputValue(ORDER_TYPE_SELECT);
    }

    public SellOrderPage enterAmount(String amount) {
        page.fill(AMOUNT_INPUT, amount);
        return this;
    }

    public SellOrderPage enterQuantity(String quantity) {
        page.fill(QUANTITY_INPUT, quantity);
        return this;
    }

    public SellOrderPage toggleCurrency() {
        page.click(CURRENCY_TOGGLE);
        return this;
    }

    public SellOrderPage clickSellAll() {
        page.click(SELL_ALL_BTN);
        return this;
    }

    public SellOrderPage clickConfirmSell() {
        page.click(CONFIRM_SELL_BTN);
        WaitUtils.waitForNetworkIdle(page);
        return this;
    }

    public String getOrderStatus() {
        WaitUtils.waitForVisible(page, ORDER_STATUS);
        return page.textContent(ORDER_STATUS);
    }

    public String getTotalValue() {
        return page.textContent(TOTAL_VALUE);
    }

    public boolean isErrorVisible() {
        return page.isVisible(ERROR_MSG);
    }

    public boolean isNoHoldingsMessageVisible() {
        return page.isVisible(NO_HOLDINGS_MSG);
    }
}
