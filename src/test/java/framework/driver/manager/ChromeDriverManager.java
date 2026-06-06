package framework.driver.manager;

import framework.context.DriverContext;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class ChromeDriverManager
        implements DriverManager {

    @Override
    public WebDriver createDriver() {

        try {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--remote-allow-origins=*");
            boolean headless = Boolean.parseBoolean(DriverContext.get("headless"));
            if (headless) {
                options.addArguments("--headless=new");
            }
            if (Boolean.parseBoolean(DriverContext.get("remote"))) {
                String gridUrl = DriverContext.get("gridUrl");
                return new RemoteWebDriver(new URL(gridUrl), options);
            }
            return new ChromeDriver(options);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize ChromeDriver", e);
        }
    }
}
