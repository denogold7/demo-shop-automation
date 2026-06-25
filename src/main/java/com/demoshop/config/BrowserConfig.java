package com.demoshop.config;

import com.demoshop.domain.enums.BrowserType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class BrowserConfig {

    private final BrowserType browserType;
    private final boolean headless;
    private final int viewportWidth;
    private final int viewportHeight;
    private final int timeoutSeconds;
    private final String locale;
    private final String timezone;

    public static BrowserConfig fromConfiguration(Configuration config) {
        return BrowserConfig.builder()
                .browserType(BrowserType.fromString(config.browser()))
                .headless(config.headless())
                .viewportWidth(config.viewportWidth())
                .viewportHeight(config.viewportHeight())
                .timeoutSeconds(config.timeoutSeconds())
                .locale(config.locale())
                .timezone(config.timezone())
                .build();
    }
}
