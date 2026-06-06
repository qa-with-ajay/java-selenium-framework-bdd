package framework.base;

import framework.constants.ConstantValues;
import framework.driver.factory.DriverFactory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {

    private static final Logger logger = LogManager.getLogger(BasePage.class);
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final JavascriptExecutor js;
    protected final Actions actions;

    protected BasePage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConstantValues.EXPLICIT_WAIT));
        this.js = (JavascriptExecutor) driver;
        this.actions = new Actions(driver);
    }

    /* =========================================================
                       ELEMENT METHODS
       ========================================================= */

    protected WebElement getElement(By locator) {

        logger.info("Finding element: {}", locator);

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    protected List<WebElement> getElements(By locator) {

        logger.info("Finding elements: {}", locator);

        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)
        );
    }

    protected boolean isDisplayed(By locator) {

        try {

            return getElement(locator).isDisplayed();

        } catch (Exception e) {

            logger.warn("Element not displayed: {}", locator);

            return false;
        }
    }

    protected boolean isEnabled(By locator) {

        try {

            return getElement(locator).isEnabled();

        } catch (Exception e) {

            return false;
        }
    }

    protected boolean isSelected(By locator) {

        try {

            return getElement(locator).isSelected();

        } catch (Exception e) {

            return false;
        }
    }

    /* =========================================================
                           CLICK METHODS
       ========================================================= */

    protected void click(By locator) {

        logger.info("Clicking element: {}", locator);

        try {

            wait.until(
                    ExpectedConditions.elementToBeClickable(locator)
            ).click();

        } catch (Exception e) {

            logger.warn(
                    "Normal click failed. Trying JS click."
            );

            clickJS(locator);
        }
    }

    protected void doubleClick(By locator) {

        logger.info("Double clicking: {}", locator);

        actions.doubleClick(
                getElement(locator)
        ).perform();
    }

    protected void rightClick(By locator) {

        logger.info("Right clicking: {}", locator);

        actions.contextClick(
                getElement(locator)
        ).perform();
    }

    protected void clickJS(By locator) {

        logger.info("JS clicking: {}", locator);

        js.executeScript(
                "arguments[0].click();",
                getElement(locator)
        );
    }

    /* =========================================================
                            TEXT METHODS
       ========================================================= */

    protected void type(By locator, String text) {

        logger.info(
                "Typing '{}' into {}",
                text,
                locator
        );

        WebElement element =
                getElement(locator);

        element.clear();

        element.sendKeys(text);
    }

    protected void append(By locator, String text) {

        logger.info(
                "Appending '{}' into {}",
                text,
                locator
        );

        getElement(locator)
                .sendKeys(text);
    }

    protected String getText(By locator) {

        String text =
                getElement(locator).getText();

        logger.info(
                "Text from {} : {}",
                locator,
                text
        );

        return text;
    }

    protected String getAttribute(
            By locator,
            String attribute
    ) {

        return getElement(locator)
                .getAttribute(attribute);
    }

    /* =========================================================
                         DROPDOWN METHODS
       ========================================================= */

    protected void selectByVisibleText(
            By locator,
            String text
    ) {

        logger.info(
                "Selecting '{}' from {}",
                text,
                locator
        );

        new Select(getElement(locator))
                .selectByVisibleText(text);
    }

    protected void selectByValue(
            By locator,
            String value
    ) {

        new Select(getElement(locator))
                .selectByValue(value);
    }

    protected void selectByIndex(
            By locator,
            int index
    ) {

        new Select(getElement(locator))
                .selectByIndex(index);
    }

    /* =========================================================
                            WAIT METHODS
       ========================================================= */

    protected void waitForVisible(By locator) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    protected void waitForClickable(By locator) {

        wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    protected void waitForInvisibility(By locator) {

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }

    protected void hardWait(long seconds) {

        try {

            Thread.sleep(seconds * 1000);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }

    /* =========================================================
                        SCROLL METHODS
       ========================================================= */

    protected void scrollIntoView(By locator) {

        logger.info(
                "Scrolling to: {}",
                locator
        );

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                getElement(locator)
        );
    }

    protected void scrollToBottom() {

        js.executeScript(
                "window.scrollTo(0,document.body.scrollHeight)"
        );
    }

    protected void scrollToTop() {

        js.executeScript(
                "window.scrollTo(0,0)"
        );
    }

    /* =========================================================
                        ACTION METHODS
       ========================================================= */

    protected void hover(By locator) {

        logger.info("Hovering on: {}", locator);

        actions.moveToElement(
                getElement(locator)
        ).perform();
    }

    protected void dragAndDrop(
            By source,
            By target
    ) {

        logger.info(
                "Dragging {} to {}",
                source,
                target
        );

        actions.dragAndDrop(
                getElement(source),
                getElement(target)
        ).perform();
    }

    /* =========================================================
                         ALERT METHODS
       ========================================================= */

    protected void acceptAlert() {

        wait.until(
                ExpectedConditions.alertIsPresent()
        ).accept();
    }

    protected void dismissAlert() {

        wait.until(
                ExpectedConditions.alertIsPresent()
        ).dismiss();
    }

    protected String getAlertText() {

        return wait.until(
                ExpectedConditions.alertIsPresent()
        ).getText();
    }

    /* =========================================================
                        WINDOW METHODS
       ========================================================= */

    protected void switchToWindow(int index) {

        List<String> windows =
                driver.getWindowHandles()
                        .stream()
                        .toList();

        driver.switchTo()
                .window(windows.get(index));
    }

    protected void switchToFrame(By locator) {

        wait.until(
                ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator)
        );
    }

    protected void switchToDefaultContent() {

        driver.switchTo().defaultContent();
    }

    /* =========================================================
                        PAGE METHODS
       ========================================================= */

    protected String getPageTitle() {

        return driver.getTitle();
    }

    protected String getCurrentUrl() {

        return driver.getCurrentUrl();
    }

    protected void refreshPage() {

        driver.navigate().refresh();
    }

    protected void navigateBack() {

        driver.navigate().back();
    }

    protected void navigateForward() {

        driver.navigate().forward();
    }

    /* =========================================================
                      JAVASCRIPT METHODS
       ========================================================= */

    protected void jsType(
            By locator,
            String value
    ) {

        js.executeScript(
                "arguments[0].value=arguments[1]",
                getElement(locator),
                value
        );
    }

    protected void highlight(By locator) {

        js.executeScript(
                "arguments[0].style.border='3px solid red'",
                getElement(locator)
        );
    }

    /* =========================================================
                         SCREENSHOT
       ========================================================= */

    protected byte[] takeScreenshot() {

        return ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.BYTES);
    }
}