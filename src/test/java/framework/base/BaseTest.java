package framework.base;

import framework.constants.ConstantValues;
import framework.context.DriverContext;
import framework.context.TestContext;
import framework.driver.factory.DriverFactory;
import framework.reporting.ExtentReportManager;
import framework.utils.JsonReader;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.TestNGCucumberRunner;

import org.testng.annotations.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps", "framework/hooks"})
public abstract class BaseTest {

    private TestNGCucumberRunner runner;

    protected abstract Class<?> getRunnerClass();

    protected TestNGCucumberRunner getRunner() {
        if (runner == null) {
            runner = new TestNGCucumberRunner(getRunnerClass());
        }
        return runner;
    }

    public abstract void setup(Object[] args);

    public Object[][] browserContext() {
        List<Map<String, String>> browsers = JsonReader.readJsonAsListOfMaps(ConstantValues.CONFIG_PATH);
        if (browsers == null || browsers.isEmpty()) {
            browsers = List.of(defaultBrowserContext());
        }
        return browsers.stream().map(browser -> new Object[]{browser}).toArray(Object[][]::new);
    }

    private Map<String, String> defaultBrowserContext() {
        Map<String, String> map = new HashMap<>();
        map.put("env", "qa");
        map.put("browser", "chrome");
        map.put("remote", "false");
        map.put("headless", "false");
        return map;
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        DriverFactory.quitDriver();
        DriverContext.clear();
        TestContext.unload();
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        if (getRunner() != null) {
            getRunner().finish();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        ExtentReportManager.getInstance().flush();
    }

}



