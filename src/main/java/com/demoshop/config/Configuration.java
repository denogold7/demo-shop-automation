package com.demoshop.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.Sources;

@Sources({"classpath:config.properties", "system:env"})
public interface Configuration extends Config {

    @Key("base.url")
    @DefaultValue("https://demowebshop.tricentis.com")
    String baseUrl();

    @Key("browser")
    @DefaultValue("chromium")
    String browser();

    @Key("headless")
    @DefaultValue("false")
    boolean headless();

    @Key("viewport.width")
    @DefaultValue("1920")
    int viewportWidth();

    @Key("viewport.height")
    @DefaultValue("1080")
    int viewportHeight();

    @Key("timeout.seconds")
    @DefaultValue("30")
    int timeoutSeconds();

    @Key("retry.count")
    @DefaultValue("0")
    int retryCount();

    @Key("screenshot.on.failure")
    @DefaultValue("true")
    boolean screenshotOnFailure();

    @Key("trace.on.failure")
    @DefaultValue("false")
    boolean traceOnFailure();

    @Key("locale")
    @DefaultValue("en-US")
    String locale();

    @Key("timezone")
    @DefaultValue("America/New_York")
    String timezone();
}
