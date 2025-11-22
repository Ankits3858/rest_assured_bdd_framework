package com.apitest.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/test/resources/config.properties";
    private static Environment environment;

    static {
        loadProperties();
    }

    private static void loadProperties() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH)) {
            properties.load(fis);
            
            // Get environment from system property or config file
            String envValue = System.getProperty("environment", properties.getProperty("environment", "staging"));
            environment = Environment.fromString(envValue);
            
            System.out.println("Loaded configuration for environment: " + environment.getValue());
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file: " + CONFIG_FILE_PATH, e);
        }
    }

    public static String getProperty(String key) {
        String value = System.getProperty(key);
        if (value == null) {
            value = properties.getProperty(key);
        }
        return value;
    }

    public static String getBaseUrl() {
        return getProperty(environment.getValue() + ".base.url");
    }

    public static String getApiKey() {
        return getProperty(environment.getValue() + ".api.key");
    }

    public static Environment getEnvironment() {
        return environment;
    }

    public static int getRequestTimeout() {
        return Integer.parseInt(getProperty("request.timeout"));
    }

    public static int getConnectionTimeout() {
        return Integer.parseInt(getProperty("connection.timeout"));
    }

    public static String getApiVersion() {
        return getProperty("api.version");
    }

    public static String getReportPath() {
        return getProperty("report.path");
    }

    public static String getScreenshotPath() {
        return getProperty("screenshot.path");
    }

    public static int getRetryCount() {
        return Integer.parseInt(getProperty("retry.count"));
    }

    public static boolean isRetryOnFailure() {
        return Boolean.parseBoolean(getProperty("retry.on.failure"));
    }

    public static String getTestDataPath() {
        return getProperty("test.data.path");
    }

    public static String getSchemaPath() {
        return getProperty("schema.path");
    }
}
