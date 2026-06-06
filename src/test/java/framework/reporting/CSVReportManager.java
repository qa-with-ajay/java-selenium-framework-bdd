package framework.reporting;

import framework.context.TestContext;
import framework.utils.DateUtils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public final class CSVReportManager {

    private static final String REPORT_PATH = "reports/" + TestContext.getInstance().getFeatureName()
            + "_" + DateUtils.getCurrentDate("yyyy-MM-dd_HH-mm-ss") + ".csv";
    private static boolean initialized = false;

    private CSVReportManager() {
    }

    public synchronized static void initializeReport() {
        if (initialized) {
            return;
        }
        try {
            File reportFile = new File(REPORT_PATH);
            File parent = reportFile.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            FileWriter writer = new FileWriter(reportFile, false);
            writer.write("Scenario Name,Status,Runtime(seconds),Captured Text\n"
            );
            writer.close();
            initialized = true;
        } catch (IOException e) {
            throw new RuntimeException("Unable to initialize CSV report", e);
        }
    }

    public synchronized static void writeRow(String scenarioName, String status, long runtime, String capturedText) {
        try (FileWriter writer = new FileWriter(REPORT_PATH, true)) {
            writer.write(String.format("\"%s\",\"%s\",\"%d\",\"%s\"%n", scenarioName, status, runtime, capturedText));
        } catch (IOException e) {
            throw new RuntimeException("Unable to write CSV report", e);
        }
    }
}