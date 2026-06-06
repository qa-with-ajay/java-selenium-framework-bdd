package framework.screenshots;

import framework.constants.ConstantValues;
import framework.driver.factory.DriverFactory;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtils {

    private ScreenshotUtils() {
    }

    public static String capture(String featureName, String scenarioName, ScreenshotType type) {
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String folderPath = "screenshots/" + featureName + "/" + scenarioName;
            File folder = new File(folderPath);
            if (!folder.exists()) {
                folder.mkdirs();
            }
            String fileName = type.name().toLowerCase() + "_" + timestamp + ".png";
            String fullPath = folderPath + "/" + fileName;
            File source = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);
            File destination = new File(fullPath);
            FileUtils.copyFile(source, destination);
            return fullPath;
        } catch (IOException e) {
            throw new RuntimeException("Failed to capture screenshot", e);
        }
    }
}