package framework.base;

import framework.constants.ConstantValues;
import framework.driver.factory.DriverFactory;

import org.openqa.selenium.OutputType;

import org.openqa.selenium.TakesScreenshot;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class BaseSteps {

    WebDriver driver;
    WebDriverWait wait;

    protected BaseSteps() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConstantValues.EXPLICIT_WAIT));
    }

    protected WebDriver getDriver() {
        return DriverFactory.getDriver();
    }

    protected void assertTrue(boolean condition) {
        Assert.assertTrue(condition);
    }

    protected byte[] screenshot() {
        return ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.BYTES);
    }
}