package com.smallcase.useq.pages.orders;

import com.microsoft.playwright.Page;
import com.smallcase.useq.utils.WaitUtils;

public class OrderModalPage {

    private final Page page;

    private static final String ORDER_MODAL = "[data-testid='order-modal']";
    private static final String ORDER_SUMMARY = "[data-testid='order-summary']";
    private static final String BROKERAGE_FEE = "[data-testid='brokerage-fee']";
    private static final String GST_AMOUNT = "[data-testid='gst-amount']";
    private static final String NET_AMOUNT = "[data-testid='net-amount']";
    private static final String REQUIRED_FUNDS = "[data-testid='required-funds']";
    private static final String AVAILABLE_FUNDS = "[data-testid='available-funds']";
    private static final String FUNDS_TO_TRANSFER = "[data-testid='funds-to-transfer']";
    private static final String CLOSE_BTN = "[data-testid='close-modal-btn']";

    public OrderModalPage(Page page) {
        this.page = page;
    }

    public boolean isModalVisible() {
        return page.isVisible(ORDER_MODAL);
    }

    public String getBrokerageFee() {
        return page.textContent(BROKERAGE_FEE);
    }

    public String getGstAmount() {
        return page.textContent(GST_AMOUNT);
    }

    public String getNetAmount() {
        return page.textContent(NET_AMOUNT);
    }

    public String getRequiredFunds() {
        return page.textContent(REQUIRED_FUNDS);
    }

    public String getAvailableFunds() {
        return page.textContent(AVAILABLE_FUNDS);
    }

    public String getFundsToTransfer() {
        return page.textContent(FUNDS_TO_TRANSFER);
    }

    public void closeModal() {
        page.click(CLOSE_BTN);
    }
}
