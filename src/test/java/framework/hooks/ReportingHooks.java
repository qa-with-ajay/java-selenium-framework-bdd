package framework.hooks;

import com.aventstack.extentreports.MediaEntityBuilder;
import framework.context.TestContext;
import framework.driver.factory.DriverFactory;
import framework.reporting.CSVReportManager;
import framework.reporting.ExtentReportManager;
import framework.reporting.ExtentTestManager;
import framework.screenshots.ScreenshotManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.util.Base64;

public class ReportingHooks {

    @Before(order = 1)
    public void startScenario(Scenario scenario) {
        CSVReportManager.initializeReport();
        ExtentTestManager.setTest(ExtentReportManager.getInstance().createTest(scenario.getName()));
    }

    @After(order = 1)
    public void finishScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            ScreenshotManager.captureFailure();
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            ExtentTestManager.getTest().fail(scenario.getName(), MediaEntityBuilder.createScreenCaptureFromBase64String(
                    Base64.getEncoder().encodeToString(screenshot)).build());
        } else {
            ScreenshotManager.captureSuccess();
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            ExtentTestManager.getTest().pass(scenario.getName(), MediaEntityBuilder.createScreenCaptureFromBase64String(
                    Base64.getEncoder().encodeToString(screenshot)).build());
        }
        ExtentTestManager.unload();
        long endTime = System.currentTimeMillis();
        long runtime = (endTime - TestContext.getInstance().getStartTime()) / 1000;
        String capturedText = String.valueOf(TestContext.getInstance().get("capturedText"));
        CSVReportManager.writeRow(scenario.getName(), scenario.getStatus().name(), runtime, capturedText);
    }
}