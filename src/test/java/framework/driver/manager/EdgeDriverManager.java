package framework.driver.manager;

import framework.context.DriverContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;

public class EdgeDriverManager implements DriverManager {
    private static final Logger logger = LogManager.getLogger(EdgeDriverManager.class.getName());
    @Override
    public WebDriver createDriver() {
        try {
            Path localDriver = Path.of("drivers", "msedgedriver.exe");
            if (Files.exists(localDriver)) {
                System.setProperty("webdriver.edge.driver", localDriver.toString());
                logger.info("Using local msedgedriver.exe to invoke Microsoft Edge browser");
            }

            EdgeOptions options = new EdgeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--remote-allow-origins=*");
            boolean headless = Boolean.parseBoolean(DriverContext.get("headless"));
            if (headless) {
                options.addArguments("--headless=new");
            }
            if (Boolean.parseBoolean(DriverContext.get("remote"))) {
                String gridUrl = DriverContext.get("gridUrl");
                logger.info("Invoked new instance of Microsoft Edge on grid");
                return new RemoteWebDriver(new URL(gridUrl), options);
            }
            logger.info("Invoked new instance of Microsoft Edge");
            return new EdgeDriver(options);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize EdgeDriver", e);
        }
    }
}
