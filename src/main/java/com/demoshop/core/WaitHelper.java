package com.demoshop.core;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.util.function.Supplier;

public class WaitHelper {

    private final Page page;
    private final int timeoutMillis;

    public WaitHelper(Page page, int timeoutSeconds) {
        this.page = page;
        this.timeoutMillis = timeoutSeconds * 1000;
    }

    public void forPageLoad() {
        page.waitForLoadState();
    }

    public void forDomContentLoaded() {
        page.waitForLoadState();
    }

    public void forElementVisible(String selector) {
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(timeoutMillis));
    }

    public void forElementVisible(Locator locator) {
        locator.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(timeoutMillis));
    }

    public void forElementEnabled(String selector) {
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.ATTACHED)
                .setTimeout(timeoutMillis));
    }

    public void forElementHidden(String selector) {
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(timeoutMillis));
    }

    public <T> T waitForCondition(Supplier<T> condition, int pollIntervalMs) {
        long deadline = System.currentTimeMillis() + timeoutMillis;
        T result;
        while (System.currentTimeMillis() < deadline) {
            result = condition.get();
            if (Boolean.TRUE.equals(result)) {
                return result;
            }
            sleep(pollIntervalMs);
        }
        throw new RuntimeException("Condition not met within " + timeoutMillis + "ms");
    }

    public void forUrlToContain(String expectedPart) {
        page.waitForURL("**" + expectedPart + "**",
                new Page.WaitForURLOptions().setTimeout(timeoutMillis));
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
