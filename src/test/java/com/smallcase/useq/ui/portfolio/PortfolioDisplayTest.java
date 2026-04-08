package com.smallcase.useq.ui.portfolio;

import com.smallcase.useq.pages.portfolio.HoldingsPage;
import com.smallcase.useq.pages.portfolio.PortfolioPage;
import com.smallcase.useq.ui.BaseUiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Portfolio")
public class PortfolioDisplayTest extends BaseUiTest {

    private PortfolioPage portfolioPage;
    private HoldingsPage holdingsPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        portfolioPage = new PortfolioPage(page);
        holdingsPage = new HoldingsPage(page);
    }

    @Test(groups = {"smoke", "portfolio", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify portfolio displays total value and P&L for user with holdings — U-01")
    public void testPortfolioWithHoldings() {
        // TODO: Login as U-01 (has holdings)
        Assert.assertTrue(portfolioPage.isPortfolioVisible());
        Assert.assertNotNull(portfolioPage.getTotalValue());
        Assert.assertNotNull(portfolioPage.getTotalPnl());
        Assert.assertNotNull(portfolioPage.getPnlPercentage());
    }

    @Test(groups = {"portfolio", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify holdings list shows correct stock details including fractional quantities")
    public void testHoldingsListDisplay() {
        // TODO: Login as U-01 (has fractional holdings)
        portfolioPage.clickHoldingsTab();

        int count = holdingsPage.getHoldingsCount();
        Assert.assertTrue(count > 0, "Holdings should be present");

        for (int i = 0; i < count; i++) {
            Assert.assertNotNull(holdingsPage.getSymbol(i));
            Assert.assertNotNull(holdingsPage.getQuantity(i));
            Assert.assertNotNull(holdingsPage.getAveragePrice(i));
            Assert.assertNotNull(holdingsPage.getCurrentValue(i));
            Assert.assertNotNull(holdingsPage.getPnl(i));
        }
    }

    @Test(groups = {"portfolio", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify empty portfolio state for user with no holdings — U-04, U-05")
    public void testEmptyPortfolioState() {
        // TODO: Login as U-05 (no holdings)
        Assert.assertTrue(portfolioPage.isEmptyStateVisible(),
                "Empty state should be shown for user with no holdings");
        Assert.assertTrue(portfolioPage.isExploreStocksCtaVisible(),
                "Explore Stocks CTA should be visible");
    }

    @Test(groups = {"portfolio", "regression"})
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify Add Funds CTA is visible in portfolio for user with insufficient balance")
    public void testAddFundsCtaInPortfolio() {
        // TODO: Login as U-03 (insufficient balance)
        Assert.assertTrue(portfolioPage.isAddFundsCtaVisible(),
                "Add Funds CTA should be visible");
    }
}
