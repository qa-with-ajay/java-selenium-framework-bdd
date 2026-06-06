package framework.config;

import framework.constants.ConstantValues;
import framework.context.DriverContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {
    private static final Properties properties = new Properties();
    private static final Logger logger = LogManager.getLogger(ConfigManager.class.getName());

    static {
        try {
            FileInputStream fis = new FileInputStream(getEnvFile());
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getUrl() {
        return getProperty("url");
    }

    public static String getUsername() {
        return getProperty("username");
    }

    public static String getPassword() {
        return getProperty("password");
    }

    private static String getEnvFile() {
        String env = DriverContext.get("env");
        return switch (env.toUpperCase()) {
            case "UAT" -> ConstantValues.UAT_CONFIG_FILE_PATH;
            case "QA" -> ConstantValues.QA_CONFIG_FILE_PATH;
            default -> {
                logger.warn("Environment not configured. running test on default environment: qa.properties");
                yield ConstantValues.QA_CONFIG_FILE_PATH;
            }
        };
    }

}