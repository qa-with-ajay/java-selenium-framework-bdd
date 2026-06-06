package framework.driver.manager;

import framework.context.DriverContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class FirefoxDriverManager implements DriverManager {
    @Override
    public WebDriver createDriver() {
        try {
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("--start-maximized");
            boolean headless = Boolean.parseBoolean(DriverContext.get("headless"));
            if (headless) {
                options.addArguments("--headless");
            }
            if (Boolean.parseBoolean(DriverContext.get("remote"))) {
                String gridUrl = DriverContext.get("gridUrl");
                return new RemoteWebDriver(new URL(gridUrl), options);
            }
            return new FirefoxDriver(options);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize FirefoxDriver", e);
        }
    }
}
