package framework.hooks;

import framework.context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.ThreadContext;

import java.io.File;

public class LoggingHooks {

    @Before(order = Integer.MIN_VALUE)
    public void initializeLogging(Scenario scenario) {
        createLogDirectory(TestContext.getInstance().getFeatureName());
    }

    @After(order = Integer.MAX_VALUE)
    public void clearLogging() {
        ThreadContext.clearAll();
    }

    private void createLogDirectory(String featureName) {
        File dir = new File("logs/" + featureName);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

}