package com.smallcase.useq.utils;

import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;

import java.io.ByteArrayInputStream;

public class AllureHelper {

    @Attachment(value = "Screenshot", type = "image/png")
    public static byte[] attachScreenshot(Page page) {
        byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
        Allure.addAttachment("Screenshot", new ByteArrayInputStream(screenshot));
        return screenshot;
    }

    public static void step(String stepName) {
        Allure.step(stepName);
    }

    public static void attachJson(String name, String json) {
        Allure.addAttachment(name, "application/json", json, ".json");
    }

    public static void attachText(String name, String text) {
        Allure.addAttachment(name, "text/plain", text, ".txt");
    }
}
