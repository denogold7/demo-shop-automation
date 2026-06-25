package com.demoshop.utils;

import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;

import java.io.ByteArrayInputStream;

public class AllureUtils {

    @Attachment(value = "Screenshot on failure", type = "image/png")
    public static byte[] saveScreenshot(byte[] screenshot) {
        return screenshot;
    }

    @Attachment(value = "Page source", type = "text/html")
    public static String savePageSource(String source) {
        return source;
    }

    public static void attachScreenshot(String name, Page page) {
        Allure.addAttachment(name, "image/png",
                new ByteArrayInputStream(page.screenshot()), ".png");
    }

    public static void attachText(String name, String content) {
        Allure.addAttachment(name, "text/plain", content);
    }
}
