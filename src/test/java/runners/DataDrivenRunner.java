package runners;

import framework.constants.ConstantKeys;
import framework.context.DriverContext;
import framework.context.TestContext;
import framework.driver.factory.DriverFactory;
import framework.utils.DataLoader;
import framework.utils.TagUtils;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import framework.base.BaseTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@CucumberOptions(tags = "@RunDataDrivenTestWithDataInjection")
public class DataDrivenRunner extends BaseTest {

    @Override
    protected Class<?> getRunnerClass() {
        return DataDrivenRunner.class;
    }

    @BeforeMethod(alwaysRun = true)
    @SuppressWarnings("unchecked")
    public void setup(Object[] args) {
        if (args == null || args.length == 0) {
            return;
        }
        Map<String, String> browserContext = (Map<String, String>) args[0];
        DriverContext.setAll(browserContext);
        setDataContext((PickleWrapper) args[1], (Object) args[2], (String) args[3]);
        DriverFactory.initDriver();
    }

    @Test(dataProvider = "dataDrivenScenarioProvider")
    public void scenario(
            Map<String, String> browserContext,
            PickleWrapper pickleWrapper,
//            FeatureWrapper featureWrapper,
            Object dataset,
            String datasetId
    ) {
        getRunner().runScenario(pickleWrapper.getPickle());
    }


    @DataProvider(name = "dataDrivenScenarioProvider", parallel = true)
    public Object[][] dataDrivenScenarioProvider() {
        Object[][] browsers = browserContext();
        Object[][] scenarios = getRunner().provideScenarios();
        List<Object[]> finalData = new ArrayList<>();
        for (Object[] browser : browsers) {
            for (Object[] scenario : scenarios) {
                PickleWrapper pickle = (PickleWrapper) scenario[0];
                String dataFile = TagUtils.getTagValue(pickle, "@DataFile");
                String xmlRootTag = TagUtils.getTagValue(pickle, "@XmlRootTag");
                String className = TagUtils.getTagValue(pickle, "@DataClass");
                if (dataFile == null) {
                    throw new RuntimeException("@DataFile tag missing");
                }
                if (className == null) {
                    throw new RuntimeException("@DataClass tag missing");
                }
                Class<?> dataClass = resolveDataClass(className);
                List<?> datasets = DataLoader.loadData(dataFile, xmlRootTag, dataClass);
                for (int i = 0; i < datasets.size(); i++) {
                    Object dataset = datasets.get(i);
                    int padding = String.valueOf(datasets.size()).length();
                    String datasetId = String.format("TC_%0" + padding + "d", i + 1);
                    finalData.add(
                            new Object[]{

                                    browser[0],

                                    scenario[0],

//                                    scenario[1],

                                    dataset,

                                    datasetId}
                    );
                }
            }
        }
        return finalData.toArray(new Object[0][0]);
    }

    private void setDataContext(PickleWrapper pickleWrapper, Object data, String id) {
        String scenarioName = sanitize(pickleWrapper.getPickle().getName()) + "_" + id;
        String featureName = sanitize(pickleWrapper.getPickle().getUri().getPath().split("features/")[1].replaceAll(".feature", ""));
        TestContext.getInstance().setFeatureName(featureName);
        TestContext.getInstance().setScenarioName(scenarioName);
        TestContext.getInstance().set(ConstantKeys.TEST_DATA.name(), data);
    }

    private Class<?> resolveDataClass(String className) {
        try {
            return Class.forName("models." + className);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Unable to load class: " + className, e);
        }
    }

    private String sanitize(String value) {
        return value.replaceAll("[^a-zA-Z0-9-_]", "_");
    }

}