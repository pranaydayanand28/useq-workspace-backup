package com.smallcase.useq.config;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BrowserConfig {

    private static final ThreadLocal<Playwright> playwrightThread = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browserThread = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> contextThread = new ThreadLocal<>();
    private static final ThreadLocal<Page> pageThread = new ThreadLocal<>();

    public static Page initBrowser() {
        Playwright playwright = Playwright.create();
        playwrightThread.set(playwright);

        boolean headless = EnvConfig.getInstance().isHeadless();
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(headless));
        browserThread.set(browser);

        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(1440, 900)
                        .setLocale("en-US"));
        contextThread.set(context);

        Page page = context.newPage();
        pageThread.set(page);
        return page;
    }

    public static Page getPage() {
        return pageThread.get();
    }

    public static void tearDown() {
        if (pageThread.get() != null) pageThread.get().close();
        if (contextThread.get() != null) contextThread.get().close();
        if (browserThread.get() != null) browserThread.get().close();
        if (playwrightThread.get() != null) playwrightThread.get().close();
    }
}
