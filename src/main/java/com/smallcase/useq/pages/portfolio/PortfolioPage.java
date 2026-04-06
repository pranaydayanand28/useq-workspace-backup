package com.smallcase.useq.pages.portfolio;

import com.microsoft.playwright.Page;
import com.smallcase.useq.utils.WaitUtils;

public class PortfolioPage {

    private final Page page;

    private static final String PORTFOLIO_CONTAINER = "[data-testid='portfolio-container']";
    private static final String TOTAL_VALUE = "[data-testid='portfolio-total-value']";
    private static final String TOTAL_PNL = "[data-testid='portfolio-total-pnl']";
    private static final String PNL_PERCENTAGE = "[data-testid='portfolio-pnl-percent']";
    private static final String CURRENCY_TOGGLE = "[data-testid='portfolio-currency-toggle']";
    private static final String CURRENCY_DISPLAY = "[data-testid='portfolio-currency-display']";
    private static final String HOLDINGS_TAB = "[data-testid='holdings-tab']";
    private static final String EMPTY_STATE = "[data-testid='portfolio-empty']";
    private static final String EXPLORE_STOCKS_CTA = "[data-testid='explore-stocks-cta']";
    private static final String OPEN_ACCOUNT_CTA = "[data-testid='open-account-cta']";
    private static final String ADD_FUNDS_CTA = "[data-testid='portfolio-add-funds-cta']";

    public PortfolioPage(Page page) {
        this.page = page;
    }

    public boolean isPortfolioVisible() {
        return page.isVisible(PORTFOLIO_CONTAINER);
    }

    public String getTotalValue() {
        return page.textContent(TOTAL_VALUE);
    }

    public String getTotalPnl() {
        return page.textContent(TOTAL_PNL);
    }

    public String getPnlPercentage() {
        return page.textContent(PNL_PERCENTAGE);
    }

    public PortfolioPage toggleCurrency() {
        page.click(CURRENCY_TOGGLE);
        WaitUtils.waitMs(500);
        return this;
    }

    public String getCurrentCurrency() {
        return page.textContent(CURRENCY_DISPLAY);
    }

    public PortfolioPage clickHoldingsTab() {
        page.click(HOLDINGS_TAB);
        return this;
    }

    public boolean isEmptyStateVisible() {
        return page.isVisible(EMPTY_STATE);
    }

    public boolean isExploreStocksCtaVisible() {
        return page.isVisible(EXPLORE_STOCKS_CTA);
    }

    public boolean isAddFundsCtaVisible() {
        return page.isVisible(ADD_FUNDS_CTA);
    }
}
