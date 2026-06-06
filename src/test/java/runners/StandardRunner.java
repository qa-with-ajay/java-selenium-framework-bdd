package runners;

import framework.context.DriverContext;
import framework.context.TestContext;
import framework.driver.factory.DriverFactory;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import org.apache.logging.log4j.ThreadContext;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import framework.base.BaseTest;

import java.util.Map;

@CucumberOptions(tags = "@RunFeature")
public class StandardRunner extends BaseTest {

    @Override
    protected Class<?> getRunnerClass() {
        return StandardRunner.class;
    }

    @BeforeMethod(alwaysRun = true)
    @SuppressWarnings("unchecked")
    public void setup(Object[] args) {
        if (args == null || args.length == 0) {
            return;
        }
        Map<String, String> browserContext = (Map<String, String>) args[0];
        DriverContext.setAll(browserContext);
        setDataContext((PickleWrapper) args[1]);
        DriverFactory.initDriver();
    }

    @Test(dataProvider = "scenarioProvider")
    public void scenario(Map<String, String> browserContext, PickleWrapper pickleWrapper, FeatureWrapper featureWrapper) {
        getRunner().runScenario(pickleWrapper.getPickle());
    }

    @DataProvider(name = "scenarioProvider", parallel = true)
    public Object[][] scenarioProvider() {
        Object[][] browsers = browserContext();
        Object[][] scenarios = getRunner().provideScenarios();
        Object[][] result = new Object[browsers.length * scenarios.length][3];
        int index = 0;
        for (Object[] browser : browsers) {
            for (Object[] scenario : scenarios) {
                result[index++] = new Object[]{
                        browser[0],
                        scenario[0],
                        scenario[1]
                };
            }
        }
        return result;
    }

    private void setDataContext(PickleWrapper pickleWrapper) {
        String scenarioName = pickleWrapper.getPickle().getName();
        String featureName = pickleWrapper.getPickle().getUri().getPath().split("features/")[1].replaceAll(".feature", "");
        ThreadContext.put("feature", featureName);
        ThreadContext.put("scenario", scenarioName);
        TestContext.getInstance().setFeatureName(featureName);
        TestContext.getInstance().setScenarioName(scenarioName);
    }

}