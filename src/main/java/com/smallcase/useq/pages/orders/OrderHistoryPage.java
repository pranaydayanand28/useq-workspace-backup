package com.smallcase.useq.pages.orders;

import com.microsoft.playwright.Page;
import com.smallcase.useq.utils.WaitUtils;

import java.util.List;

public class OrderHistoryPage {

    private final Page page;

    private static final String ORDER_HISTORY_LIST = "[data-testid='order-history-list']";
    private static final String ORDER_ROW = "[data-testid='order-row']";
    private static final String ORDER_STATUS_BADGE = "[data-testid='order-status-badge']";
    private static final String CANCEL_ORDER_BTN = "[data-testid='cancel-order-btn']";
    private static final String EMPTY_STATE = "[data-testid='order-history-empty']";

    public OrderHistoryPage(Page page) {
        this.page = page;
    }

    public boolean isOrderHistoryVisible() {
        return page.isVisible(ORDER_HISTORY_LIST);
    }

    public int getOrderCount() {
        return page.locator(ORDER_ROW).count();
    }

    public String getOrderStatus(int index) {
        return page.locator(ORDER_STATUS_BADGE).nth(index).textContent();
    }

    public void cancelOrder(int index) {
        page.locator(CANCEL_ORDER_BTN).nth(index).click();
        WaitUtils.waitForNetworkIdle(page);
    }

    public boolean isEmptyStateVisible() {
        return page.isVisible(EMPTY_STATE);
    }
}
