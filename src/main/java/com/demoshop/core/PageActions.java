package com.demoshop.core;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class PageActions {

    private static final Logger log = LoggerFactory.getLogger(PageActions.class);
    private final Page page;

    public PageActions(Page page) {
        this.page = page;
    }

    @Step("Navigate to {url}")
    public void navigate(String url) {
        log.debug("Navigating to: {}", url);
        page.navigate(url);
    }

    @Step("Click element: {selector}")
    public void click(String selector) {
        log.debug("Clicking: {}", selector);
        page.click(selector);
    }

    @Step("Click element")
    public void click(Locator locator) {
        log.debug("Clicking locator");
        locator.click();
    }

    @Step("Fill field '{0}' with value")
    public void fill(String selector, String value) {
        log.debug("Filling '{}' with value", selector);
        page.fill(selector, value);
    }

    @Step("Type text '{1}' into {0}")
    public void type(String selector, String value) {
        log.debug("Typing '{}' into '{}'", value, selector);
        page.type(selector, value);
    }

    @Step("Select option '{1}' from {0}")
    public void selectOption(String selector, String value) {
        log.debug("Selecting '{}' from '{}'", value, selector);
        page.selectOption(selector, value);
    }

    @Step("Select checkbox/radio: {selector}")
    public void check(String selector) {
        log.debug("Checking: {}", selector);
        page.check(selector);
    }

    public String getText(String selector) {
        return page.textContent(selector);
    }

    public String getText(Locator locator) {
        return locator.textContent();
    }

    public String getAttribute(String selector, String attribute) {
        return page.getAttribute(selector, attribute);
    }

    public boolean isVisible(String selector) {
        return page.isVisible(selector);
    }

    public boolean isVisible(Locator locator) {
        return locator.isVisible();
    }

    @Step("Wait for element to be visible: {selector}")
    public void waitForVisible(String selector) {
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE));
    }

    @Step("Wait for element to be visible")
    public void waitForVisible(Locator locator) {
        locator.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
    }

    public void waitForPageLoad() {
        page.waitForLoadState();
    }

    public String getCurrentUrl() {
        return page.url();
    }

    public String getTitle() {
        return page.title();
    }

    public void scrollToElement(String selector) {
        page.locator(selector).scrollIntoViewIfNeeded();
    }

    public void scrollToElement(Locator locator) {
        locator.scrollIntoViewIfNeeded();
    }

    public void hover(String selector) {
        page.hover(selector);
    }

    public void hover(Locator locator) {
        locator.hover();
    }

    public Locator locate(String selector) {
        return page.locator(selector);
    }

    public List<String> getTexts(String selector) {
        return page.locator(selector).allTextContents();
    }
}
