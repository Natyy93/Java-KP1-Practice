package config;

import constants.FrameworkConstants;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigManager.class
                .getClassLoader()
                .getResourceAsStream(
                        FrameworkConstants.CONFIG_FILE_PATH
                )) {

            if (input == null) {
                throw new RuntimeException(
                        "Configuration file not found"
                );
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to load configuration file", e
            );
        }
    }

    private ConfigManager() {
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);

        if (value == null) {
            throw new RuntimeException(
                    "Configuration property not found: " + key
            );
        }

        return value;
    }

    public static String getBaseUrl() {
        return getProperty("base.url");
    }

    public static String getBrowser() {
        return getProperty("browser");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(
                getProperty("headless")
        );
    }

    public static int getTimeout() {
        return Integer.parseInt(
                getProperty("timeout")
        );
    }

    public static String getExpectedRegistrationDomain() {
        return getProperty("expected.registration.domain");
    }
}