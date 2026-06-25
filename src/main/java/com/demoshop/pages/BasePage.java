package com.demoshop.pages;

import com.demoshop.core.PageActions;
import com.demoshop.core.WaitHelper;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BasePage {

    protected static final Logger log = LoggerFactory.getLogger(BasePage.class);
    private static String baseUrl = "https://demowebshop.tricentis.com";

    protected final Page page;
    protected final PageActions actions;
    protected final WaitHelper wait;

    public static void setBaseUrl(String url) {
        baseUrl = url;
    }

    protected BasePage(Page page) {
        this.page = page;
        this.actions = new PageActions(page);
        this.wait = new WaitHelper(page, 30);
    }

    @Step("Navigate to the page")
    public void navigate() {
        actions.navigate(resolveUrl(getPageUrl()));
        wait.forPageLoad();
    }

    public void navigate(String relativeUrl) {
        actions.navigate(resolveUrl(relativeUrl));
        wait.forPageLoad();
    }

    private String resolveUrl(String url) {
        if (url == null || url.isEmpty() || url.startsWith("http://") || url.startsWith("https://")) {
            return url;
        }
        String base = baseUrl != null ? baseUrl.replaceAll("/+$", "") : "";
        String path = url.startsWith("/") ? url : "/" + url;
        return base + path;
    }

    public String getCurrentUrl() {
        return actions.getCurrentUrl();
    }

    public String getPageTitle() {
        return actions.getTitle();
    }

    public boolean isOnPage() {
        return actions.getCurrentUrl().contains(getPageUrl());
    }

    protected abstract String getPageUrl();

    @Step("Take screenshot")
    public byte[] takeScreenshot() {
        return page.screenshot();
    }
}
