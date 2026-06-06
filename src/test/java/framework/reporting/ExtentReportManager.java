package framework.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import framework.context.TestContext;
import framework.utils.DateUtils;
import org.apache.commons.lang3.SystemUtils;

import java.io.File;
import java.text.DateFormat;

public class ExtentReportManager {
    private static volatile ExtentReports extent;
    private static final String REPORT_PATH = "reports/" + TestContext.getInstance().getFeatureName()
            + "_" + DateUtils.getCurrentDate("yyyy-MM-dd_HH-mm-ss") + ".html";

    public static ExtentReports getInstance() {
        if (extent == null) {
            synchronized (ExtentReportManager.class) {
                if (extent == null) {
                    extent = new ExtentReports();
                    ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
                    spark.config().setReportName("BDD Automation Report");
                    spark.config().setDocumentTitle("Test Execution");
                    extent.attachReporter(spark);
                }
            }
        }
        return extent;
    }
}
