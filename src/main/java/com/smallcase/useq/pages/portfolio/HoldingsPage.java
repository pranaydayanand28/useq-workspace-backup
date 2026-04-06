package com.smallcase.useq.pages.portfolio;

import com.microsoft.playwright.Page;

public class HoldingsPage {

    private final Page page;

    private static final String HOLDINGS_LIST = "[data-testid='holdings-list']";
    private static final String HOLDING_ROW = "[data-testid='holding-row']";
    private static final String HOLDING_SYMBOL = "[data-testid='holding-symbol']";
    private static final String HOLDING_QTY = "[data-testid='holding-qty']";
    private static final String HOLDING_AVG_PRICE = "[data-testid='holding-avg-price']";
    private static final String HOLDING_CURRENT_VALUE = "[data-testid='holding-current-value']";
    private static final String HOLDING_PNL = "[data-testid='holding-pnl']";

    public HoldingsPage(Page page) {
        this.page = page;
    }

    public int getHoldingsCount() {
        return page.locator(HOLDING_ROW).count();
    }

    public String getSymbol(int index) {
        return page.locator(HOLDING_SYMBOL).nth(index).textContent();
    }

    public String getQuantity(int index) {
        return page.locator(HOLDING_QTY).nth(index).textContent();
    }

    public String getAveragePrice(int index) {
        return page.locator(HOLDING_AVG_PRICE).nth(index).textContent();
    }

    public String getCurrentValue(int index) {
        return page.locator(HOLDING_CURRENT_VALUE).nth(index).textContent();
    }

    public String getPnl(int index) {
        return page.locator(HOLDING_PNL).nth(index).textContent();
    }
}
