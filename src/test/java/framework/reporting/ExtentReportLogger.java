package framework.reporting;

import com.aventstack.extentreports.Status;

public final class ExtentReportLogger {

    private ExtentReportLogger() {
    }

    public static void info(String message) {
        ExtentTestManager.getTest().log(Status.INFO, message);
    }

    public static void pass(String message) {
        ExtentTestManager.getTest().pass(message);
    }

    public static void fail(String message) {
        ExtentTestManager.getTest().fail(message);
    }

    public static void warning(String message) {
        ExtentTestManager.getTest().warning(message);
    }
}