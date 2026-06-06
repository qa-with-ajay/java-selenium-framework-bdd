package framework.driver.factory;

import framework.constants.ConstantKeys;
import framework.constants.ConstantValues;
import framework.context.DriverContext;

import framework.driver.manager.ChromeDriverManager;
import framework.driver.manager.DriverManager;

import framework.driver.manager.EdgeDriverManager;
import framework.driver.manager.FirefoxDriverManager;
import framework.driver.enums.BrowserType;
import org.openqa.selenium.WebDriver;

public final class DriverFactory {

    private DriverFactory() {
    }

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static void initDriver() {
        if (DRIVER.get() != null) {
            return;
        }
        DriverManager manager = getManager();
        DRIVER.set(manager.createDriver());
    }

    public static DriverManager getManager() {
        String browser = DriverContext.get(ConstantValues.BROWSER);
        BrowserType browserType = BrowserType.valueOf(browser.toUpperCase());
        String remote = DriverContext.get(ConstantValues.REMOTE); // Could be null
        if (Boolean.parseBoolean(remote)) {
            return new ChromeDriverManager(); // Placeholder for remote driver manager
        } else {
            switch (browserType) {
                case MSEDGE:
                    return new EdgeDriverManager();
                case FIREFOX:
                    return new FirefoxDriverManager();
                case CHROME:
                default:
                    return new ChromeDriverManager();
            }
        }
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        if (DRIVER.get() != null) {
            DRIVER.get().quit();
            DRIVER.remove();
        }
    }
}
