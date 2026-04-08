package com.smallcase.useq.pages.onboarding;

import com.microsoft.playwright.Page;
import com.smallcase.useq.utils.WaitUtils;

public class InvestmentProfilePage {

    private final Page page;

    private static final String PROFILE_FORM = "[data-testid='investment-profile-form']";
    private static final String INCOME_RANGE_SELECT = "[data-testid='income-range']";
    private static final String EXPERIENCE_SELECT = "[data-testid='trading-experience']";
    private static final String RISK_TOLERANCE_SELECT = "[data-testid='risk-tolerance']";
    private static final String SUBMIT_BTN = "[data-testid='submit-profile-btn']";
    private static final String PROFILE_COMPLETE = "[data-testid='profile-complete']";

    public InvestmentProfilePage(Page page) {
        this.page = page;
    }

    public boolean isProfileFormVisible() {
        return page.isVisible(PROFILE_FORM);
    }

    public InvestmentProfilePage selectIncomeRange(String range) {
        page.click(INCOME_RANGE_SELECT);
        page.click("text=" + range);
        return this;
    }

    public InvestmentProfilePage selectExperience(String experience) {
        page.click(EXPERIENCE_SELECT);
        page.click("text=" + experience);
        return this;
    }

    public InvestmentProfilePage selectRiskTolerance(String tolerance) {
        page.click(RISK_TOLERANCE_SELECT);
        page.click("text=" + tolerance);
        return this;
    }

    public void submitProfile() {
        page.click(SUBMIT_BTN);
        WaitUtils.waitForNetworkIdle(page);
    }

    public boolean isProfileComplete() {
        return page.isVisible(PROFILE_COMPLETE);
    }
}
