package framework.constants;

public final class ConstantValues {

    private ConstantValues() {
    }

    public static final String USER_DIR = System.getProperty("user.dir");
    public static final String DATA_FILE_DIR = USER_DIR+"/src/test/resources/testdata/";
    public static final String CONFIG_PATH = USER_DIR+"/src/test/resources/config/browser_config.json";
    public static final String QA_CONFIG_FILE_PATH = USER_DIR+"/src/test/resources/config/env/qa.properties";
    public static final String UAT_CONFIG_FILE_PATH =USER_DIR+"/src/test/resources/config/env/uat.properties";
    public static final int EXPLICIT_WAIT = 20;
    public static final int IMPLICIT_WAIT = 10;
    public static final String REPORT_PATH = "reports/";
    public static final String SCREENSHOT_PATH = "screenshots/";
    public static final String LOCAL = "local";
    public static final String REMOTE = "remote";
    public static final String BROWSER = "browser";
    public static final String HEADLESS = "headless";
    public static final String BASE_URL = "baseUrl";
    public static final String ENV = "env";


}