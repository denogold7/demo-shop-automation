package com.demoshop.tests.base;

import com.demoshop.config.BrowserConfig;
import com.demoshop.config.Configuration;
import com.demoshop.core.BrowserManager;
import com.demoshop.factories.PageFactory;
import com.demoshop.pages.BasePage;
import com.demoshop.pages.HomePage;
import com.demoshop.utils.AllureUtils;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BaseTest {

    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);
    protected static final Configuration CONFIG = ConfigFactory.create(Configuration.class);

    private final BrowserManager browserManager = new BrowserManager();

    protected Page page;
    protected PageFactory pageFactory;
    protected HomePage homePage;

    @BeforeEach
    @Step("Test setup: initialize browser and page objects")
    void setUp(TestInfo testInfo) {
        log.info("Starting test: {}", testInfo.getDisplayName());

        BasePage.setBaseUrl(CONFIG.baseUrl());
        BrowserConfig browserConfig = BrowserConfig.fromConfiguration(CONFIG);
        page = browserManager.createPage(browserConfig);

        pageFactory = new PageFactory(page);
        homePage = pageFactory.createHomePage();
        homePage.navigate();
    }

    @AfterEach
    @Step("Test teardown: capture artifacts and close browser")
    protected void tearDown(TestInfo testInfo) {
        boolean failed = testInfo.getTags().contains("expectedFailure") ? false :
                page != null && testInfo.getTestMethod().isPresent();

        if (page != null) {
            if (failed && CONFIG.screenshotOnFailure()) {
                AllureUtils.saveScreenshot(page.screenshot());
                AllureUtils.savePageSource(page.content());
            }
        }

        browserManager.close();
        log.info("Completed test: {}", testInfo.getDisplayName());
    }

    protected void navigateToHome() {
        homePage.navigate();
    }
}
