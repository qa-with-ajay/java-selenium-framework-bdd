package framework.context;

import io.cucumber.messages.types.TestStepResultStatus;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class TestContext {

    private static final ThreadLocal<TestContext> CONTEXT =
            ThreadLocal.withInitial(TestContext::new);

    /* ================= SCENARIO METADATA ================= */

    private String featureFile;
    private long startTime;
    private String featureName;
    private String scenarioName;
    private String datasetInfo;

    public String getExecutionName() {
        return executionName;
    }

    public void setExecutionName(String executionName) {
        this.executionName = executionName;
    }

    private String executionName;
    /* ================= EXECUTION ================= */

    private String activeWindowType;
    private String screenshotPath;

    private TestStepResultStatus stepStatus =
            TestStepResultStatus.PASSED;

    /* ================= RUNTIME STORAGE ================= */

    public Map<String, Object> getAttributes() {
        return attributes;
    }

    private final Map<String, Object> attributes =
            new ConcurrentHashMap<>();

    private TestContext() {}

    /* ================= THREAD ACCESS ================= */

    public static TestContext getInstance() {
        return CONTEXT.get();
    }

    public static void unload() {
        CONTEXT.remove();
    }

    /* ================= METADATA ================= */

    public String getFeatureFile() {
        return featureFile;
    }

    public void setFeatureFile(String featureFile) {
        this.featureFile = featureFile;
    }

    public String getFeatureName() {
        return featureName;
    }

    public void setFeatureName(String featureName) {
        this.featureName = featureName;
    }

    public String getScenarioName() {
        return scenarioName;
    }

    public void setScenarioName(String scenarioName) {
        this.scenarioName = scenarioName;
    }

    public String getDatasetInfo() {
        return datasetInfo;
    }

    public void setDatasetInfo(String datasetInfo) {
        this.datasetInfo = datasetInfo;
    }

    /* ================= EXECUTION ================= */

    public String getActiveWindowType() {
        return activeWindowType;
    }

    public void setActiveWindowType(String activeWindowType) {
        this.activeWindowType = activeWindowType;
    }

    public String getScreenshotPath() {
        return screenshotPath;
    }

    public void setScreenshotPath(String screenshotPath) {
        this.screenshotPath = screenshotPath;
    }

    public TestStepResultStatus getStepStatus() {
        return stepStatus;
    }

    public void setStepStatus(
            TestStepResultStatus stepStatus
    ) {
        this.stepStatus = stepStatus;
    }

    /* ================= ATTRIBUTES ================= */

    public void set(String key, Object value) {
        attributes.put(key, value);
    }

    public Object get(String key) {
        return attributes.get(key);
    }

    public <T> T get(String key, Class<T> clazz) {
        return clazz.cast(attributes.get(key));
    }

    public void remove(String key) {
        attributes.remove(key);
    }

    public void clearAttributes() {
        attributes.clear();
    }

    public Map<String, Object> getAll() {
        return attributes;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }
}