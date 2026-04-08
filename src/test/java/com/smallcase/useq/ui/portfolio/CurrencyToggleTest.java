package com.smallcase.useq.ui.portfolio;

import com.smallcase.useq.pages.portfolio.PortfolioPage;
import com.smallcase.useq.ui.BaseUiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Currency Toggle")
public class CurrencyToggleTest extends BaseUiTest {

    private PortfolioPage portfolioPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        portfolioPage = new PortfolioPage(page);
    }

    @Test(groups = {"currency", "portfolio", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify currency toggle switches portfolio values between INR and USD")
    public void testCurrencyTogglePortfolio() {
        // TODO: Login as U-01
        String valueBefore = portfolioPage.getTotalValue();
        String currencyBefore = portfolioPage.getCurrentCurrency();

        portfolioPage.toggleCurrency();

        String valueAfter = portfolioPage.getTotalValue();
        String currencyAfter = portfolioPage.getCurrentCurrency();

        Assert.assertNotEquals(currencyBefore, currencyAfter, "Currency should change after toggle");
        Assert.assertNotEquals(valueBefore, valueAfter, "Value should change with currency toggle");
    }

    @Test(groups = {"currency", "portfolio", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify P&L values update when currency is toggled")
    public void testPnlUpdatesOnCurrencyToggle() {
        // TODO: Login as U-01
        String pnlBefore = portfolioPage.getTotalPnl();
        portfolioPage.toggleCurrency();
        String pnlAfter = portfolioPage.getTotalPnl();

        Assert.assertNotEquals(pnlBefore, pnlAfter,
                "P&L value should change when currency is toggled");
    }
}
