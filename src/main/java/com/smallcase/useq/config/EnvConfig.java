package com.smallcase.useq.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class EnvConfig {

    private static EnvConfig instance;
    private final Properties properties;

    private EnvConfig() {
        properties = new Properties();
        String env = System.getProperty("env", "staging");
        try (FileInputStream fis = new FileInputStream("config/" + env + ".properties")) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config for env: " + env, e);
        }
    }

    public static synchronized EnvConfig getInstance() {
        if (instance == null) {
            instance = new EnvConfig();
        }
        return instance;
    }

    public String get(String key) {
        String value = properties.getProperty(key);
        if (value != null && value.startsWith("${") && value.endsWith("}")) {
            String envVar = value.substring(2, value.length() - 1);
            return System.getenv(envVar) != null ? System.getenv(envVar) : value;
        }
        return value;
    }

    public String getBaseUrl() {
        return get("base.url");
    }

    public String getPlatformApiUrl() {
        return get("platform.api.url");
    }

    public String getTtApiUrl() {
        return get("tt.api.url");
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(get("browser.headless"));
    }

    public boolean isMarketHoursOverride() {
        return Boolean.parseBoolean(get("market.hours.override"));
    }

    public String getTestOtp() {
        return get("test.otp");
    }
}
