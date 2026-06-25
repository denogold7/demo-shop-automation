package com.demoshop.core;

import com.demoshop.config.BrowserConfig;
import com.demoshop.domain.enums.BrowserType;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;

public class BrowserManager {

    private static final Logger log = LoggerFactory.getLogger(BrowserManager.class);
    private static final ThreadLocal<Playwright> playwrightThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<com.microsoft.playwright.Browser> browserThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> contextThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<Page> pageThreadLocal = new ThreadLocal<>();

    public Page createPage(BrowserConfig config) {
        close();
        Playwright playwright = Playwright.create();
        playwrightThreadLocal.set(playwright);

        com.microsoft.playwright.Browser browser = launchBrowser(playwright, config);
        browserThreadLocal.set(browser);

        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                .setViewportSize(config.getViewportWidth(), config.getViewportHeight())
                .setLocale(config.getLocale())
                .setTimezoneId(config.getTimezone());

        BrowserContext context = browser.newContext(contextOptions);
        contextThreadLocal.set(context);

        Page page = context.newPage();
        pageThreadLocal.set(page);

        page.setDefaultTimeout(config.getTimeoutSeconds() * 1000L);

        log.info("Browser launched: {} | headless: {} | viewport: {}x{}",
                config.getBrowserType(), config.isHeadless(),
                config.getViewportWidth(), config.getViewportHeight());

        return page;
    }

    public Page createPageWithTrace(BrowserConfig config, Path tracePath) {
        Page page = createPage(config);
        getContext().tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));
        return page;
    }

    public void stopTrace(boolean saveTrace) {
        BrowserContext context = contextThreadLocal.get();
        if (context != null && saveTrace) {
            try {
                context.tracing().stop(new Tracing.StopOptions()
                        .setPath(Path.of("target/traces/trace.zip")));
            } catch (Exception e) {
                log.warn("Failed to save trace: {}", e.getMessage());
            }
        }
    }

    public void close() {
        try {
            if (pageThreadLocal.get() != null) {
                pageThreadLocal.get().close();
                pageThreadLocal.remove();
            }
            if (contextThreadLocal.get() != null) {
                contextThreadLocal.get().close();
                contextThreadLocal.remove();
            }
            if (browserThreadLocal.get() != null) {
                browserThreadLocal.get().close();
                browserThreadLocal.remove();
            }
            if (playwrightThreadLocal.get() != null) {
                playwrightThreadLocal.get().close();
                playwrightThreadLocal.remove();
            }
        } catch (Exception e) {
            log.warn("Error during browser cleanup: {}", e.getMessage());
        }
    }

    public Page getPage() {
        return pageThreadLocal.get();
    }

    public BrowserContext getContext() {
        return contextThreadLocal.get();
    }

    private com.microsoft.playwright.Browser launchBrowser(Playwright playwright, BrowserConfig config) {
        com.microsoft.playwright.BrowserType.LaunchOptions options = new com.microsoft.playwright.BrowserType.LaunchOptions()
                .setHeadless(config.isHeadless());
        return switch (config.getBrowserType()) {
            case CHROMIUM -> playwright.chromium().launch(options);
            case FIREFOX -> playwright.firefox().launch(options);
            case WEBKIT -> playwright.webkit().launch(options);
        };
    }
}
