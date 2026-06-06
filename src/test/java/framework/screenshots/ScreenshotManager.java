package framework.screenshots;

import framework.context.TestContext;
import framework.driver.factory.DriverFactory;
import framework.reporting.ExtentTestManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public final class ScreenshotManager {

    private ScreenshotManager() {
    }

    public static void captureFailure() {
        capture(ScreenshotType.FAILURE);
    }

    public static void captureSuccess() {
        capture(ScreenshotType.SUCCESS);
    }

    public static void captureStep() {
        capture(ScreenshotType.STEP);
    }

    public static void captureManual() {
        capture(ScreenshotType.MANUAL);
    }

    public static String captureBase64() {
        return ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BASE64);
    }

    private static void capture(ScreenshotType type) {

        String feature = TestContext.getInstance().getFeatureName();
        String scenario = TestContext.getInstance().getScenarioName();
        String path = ScreenshotUtils.capture(sanitize(feature), sanitize(scenario), type);
        TestContext.getInstance().setScreenshotPath(path);
        attachToExtent(path);
    }

    private static void attachToExtent(String path) {
        try {
            if (ExtentTestManager.getTest() != null) {
                ExtentTestManager.getTest().addScreenCaptureFromPath(path);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String sanitize(String value) {
        return value.replaceAll("[\\\\/:*?\"<>|]", "_").trim();
    }
}