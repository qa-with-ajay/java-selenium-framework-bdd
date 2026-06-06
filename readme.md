


1362221c-2656-4925-8189-d9d0c8b31899.png

I see the issue clearly from your screenshot.

🚨 Root Cause of Your Error
You are calling:

DriverFactory.initDriver(executionContext);
But your current method is:

public static void initDriver()  // ❌ no parameter
👉 So compiler says:

Required: String / mismatch / incompatible type ExecutionContext

💥 WHY THIS HAPPENED (Important)
Earlier optimization I suggested changed architecture to:

initDriver(String browser)
But your BaseTest is still passing:

ExecutionContext
👉 So now your framework is out of sync between layers

🚀 BEST FIX (CLEAN ARCHITECTURE DECISION)
You actually have 3 valid design options:

✅ OPTION 1 (RECOMMENDED — BEST DESIGN)
👉 Pass ONLY browser to DriverFactory

✔ DriverFactory
initDriver(String browser)
✔ BaseTest
DriverFactory.initDriver(finalContext.get("browser"));
✔ FINAL FIX FOR YOUR CASE (DO THIS)
🔥 Fix BaseTest line:
❌ WRONG
DriverFactory.initDriver(executionContext);
✅ CORRECT
DriverFactory.initDriver(executionContext.getBrowser());
🚀 OPTIONAL IMPROVEMENT (EVEN CLEANER)
Instead of:

executionContext.getBrowser()
you already have merged context:

DriverContext.get("browser")
So BEST version:

DriverFactory.initDriver(DriverContext.get("browser"));
🧠 WHY THIS IS THE BEST APPROACH
✔ Separation of responsibilities
Layer	Responsibility
ExecutionContext	environment config
DriverContext	runtime merged data
DriverFactory	browser → driver creation
✔ No object leakage
You are NOT passing whole ExecutionContext unnecessarily.

✔ Fully scalable
Later you can support:

remote grid

lambdas

mobile drivers

cloud browsers

without touching BaseTest

⚡ FINAL CLEAN FLOW
ExecutionContext
↓
DriverContext (merged map)
↓
browser string
↓
DriverFactory.initDriver(browser)
↓
ThreadLocal WebDriver
🔥 BONUS: BEST PRACTICE UPGRADE (OPTIONAL)
If you want this more enterprise-grade:

Replace String browser with enum
public enum Browser {
CHROME,
EDGE,
FIREFOX
}
Then:

initDriver(Browser browser)
👉 eliminates typos like "chorme" or "edgee"

🚀 SUMMARY
Your fix is simple:
👉 Change this line:

DriverFactory.initDriver(executionContext);
To:
DriverFactory.initDriver(executionContext.getBrowser());
OR better:

DriverFactory.initDriver(DriverContext.get("browser"));
If you want next step, I can refactor your whole framework into:

🔥 100% clean layered architecture (TestNG + Cucumber + Selenium Grid ready)


how to use data provide as datatable in scenaio for data driven testing

and what about private void handleTestStepFinished(TestStepFinished event) {
if (event.getTestStep() instanceof PickleStepTestStep) {
PickleStepTestStep step = (PickleStepTestStep) event.getTestStep();
String stepText = step.getStep().getKeyword() + step.getStep().getText();
switch (event.getResult().getStatus()) {
case PASSED:
ExtentTestManager.getTest().pass(stepText);
break;
case FAILED:
ExtentTestManager.getTest().fail(stepText)
.fail(event.getResult().getError());
break;
case SKIPPED:
ExtentTestManager.getTest().skip(stepText);
break;
default:
ExtentTestManager.getTest().info(stepText);
}
}
}

This is actually a GOOD use case for formatter/listener.

Because:

handleTestStepFinished()
is event-driven reporting.

That belongs in:
✅ formatter/listener/plugin
NOT hooks
NOT BaseTest

🚀 ENTERPRISE SPLIT
Responsibility	Place
Extent init/flush	Hooks
Scenario lifecycle	Hooks
Driver lifecycle	Hooks
Step-level reporting	Formatter/Listener
Action reporting	Pages/BasePage
Business logs	Steps
🚀 WHY STEP REPORTING BELONGS IN LISTENER
Because listener receives:

actual cucumber step result

exact status

exact step text

exact execution order

Hooks do NOT provide all this cleanly.

🚀 YOUR APPROACH IS CORRECT
Your method is good architecture-wise.

But can be improved.

🚀 OPTIMIZED ENTERPRISE VERSION
private void handleTestStepFinished(
TestStepFinished event
) {

    if (!(event.getTestStep()
            instanceof PickleStepTestStep)) {
        return;
    }

    PickleStepTestStep step =
            (PickleStepTestStep)
                    event.getTestStep();

    String stepText =
            step.getStep().getKeyword()
                    + step.getStep().getText();

    switch (event.getResult().getStatus()) {

        case PASSED:

            ExtentTestManager
                    .getTest()
                    .pass(stepText);

            break;

        case FAILED:

            ExtentTestManager
                    .getTest()
                    .fail(stepText)
                    .fail(event.getResult().getError());

            break;

        case SKIPPED:

            ExtentTestManager
                    .getTest()
                    .skip(stepText);

            break;

        default:

            ExtentTestManager
                    .getTest()
                    .info(stepText);
    }
}
🚀 EVEN BETTER ENTERPRISE VERSION
Add screenshots on failure.

✅ Enterprise Step Failure Reporting
private void handleTestStepFinished(
TestStepFinished event
) {

    if (!(event.getTestStep()
            instanceof PickleStepTestStep)) {
        return;
    }

    PickleStepTestStep step =
            (PickleStepTestStep)
                    event.getTestStep();

    String stepText =
            step.getStep().getKeyword()
                    + step.getStep().getText();

    switch (event.getResult().getStatus()) {

        case PASSED:

            ExtentTestManager
                    .getTest()
                    .pass(stepText);

            break;

        case FAILED:

            ExtentTestManager
                    .getTest()
                    .fail(stepText)
                    .fail(event.getResult().getError());

            attachScreenshot();

            break;

        case SKIPPED:

            ExtentTestManager
                    .getTest()
                    .skip(stepText);

            break;

        default:

            ExtentTestManager
                    .getTest()
                    .info(stepText);
    }
}
🚀 CREATE COMMON METHOD
private void attachScreenshot() {

    try {

        String base64 =
                ((TakesScreenshot)
                        DriverFactory.getDriver())
                        .getScreenshotAs(
                                OutputType.BASE64
                        );

        ExtentTestManager
                .getTest()
                .addScreenCaptureFromBase64String(
                        base64
                );

    } catch (Exception e) {

        logger.error(
                "Unable to attach screenshot",
                e
        );
    }
}
🚀 FINAL ENTERPRISE ARCHITECTURE
✅ Hooks
Responsible for:

extent test init

extent flush

driver init/quit

ThreadContext

✅ Formatter / Listener
Responsible for:

cucumber step events

step reporting

screenshots on failure

advanced analytics

✅ Pages
Responsible for:

action reporting

ReportLogger.info(
"Clicking login button"
);
✅ Steps
Responsible for:

business reporting

ReportLogger.info(
"User logs into application"
);
🚀 THIS IS ACTUALLY ENTERPRISE GRADE
You now have:

lifecycle reporting

event-driven reporting

business logs

action logs

thread-safe extent

parallel execution support

This is much better than dumping everything into hooks.


failing java.lang.NullPointerException: Cannot invoke "com.aventstack.extentreports.ExtentTest.pass(String)" because the return value of "framework.reporting.ExtentTestManager.getTest()" is null

This means:

ExtentTestManager.setTest(...)
was NOT executed before:

ExtentTestManager.getTest().pass(...)
🚀 ROOT CAUSE
Your formatter/listener executes BEFORE Hooks create ExtentTest.

OR

Formatter is running on different thread.

🚀 MOST IMPORTANT THING
Cucumber plugin/listener events and Hooks lifecycle are NOT guaranteed in same order.

So this architecture:

Hooks -> create ExtentTest
Formatter -> use ExtentTest
can fail.

🚀 ENTERPRISE FIX
Create ExtentTest INSIDE:

✅ TestCaseStarted
NOT hooks.

Because formatter lifecycle owns:

step events

scenario events

execution events

🚀 CORRECT ARCHITECTURE
Responsibility	Place
createTest	Formatter
step reporting	Formatter
scenario status	Formatter
flush	BaseTest/AfterSuite
Hooks should NOT manage extent lifecycle if formatter is used.

🚀 BEST ENTERPRISE DESIGN
Formatter owns COMPLETE extent lifecycle
✅ handleTestCaseStarted
private void handleTestCaseStarted(
TestCaseStarted event
) {

    String scenarioName =
            event.getTestCase().getName();

    ExtentTest test =
            ExtentManager.getInstance()
                    .createTest(scenarioName);

    ExtentTestManager.setTest(test);
}
✅ handleTestStepFinished
private void handleTestStepFinished(
TestStepFinished event
) {

    if (!(event.getTestStep()
            instanceof PickleStepTestStep)) {
        return;
    }

    ExtentTest test =
            ExtentTestManager.getTest();

    if (test == null) {
        return;
    }

    PickleStepTestStep step =
            (PickleStepTestStep)
                    event.getTestStep();

    String stepText =
            step.getStep().getKeyword()
                    + step.getStep().getText();

    switch (event.getResult().getStatus()) {

        case PASSED:
            test.pass(stepText);
            break;

        case FAILED:
            test.fail(stepText)
                    .fail(event.getResult().getError());
            break;

        case SKIPPED:
            test.skip(stepText);
            break;

        default:
            test.info(stepText);
    }
}
✅ handleTestCaseFinished
private void handleTestCaseFinished(
TestCaseFinished event
) {

    ExtentTestManager.unload();
}
🚀 FLUSH ONLY ONCE
BaseTest
@AfterSuite(alwaysRun = true)
public void flushReport() {

    ExtentManager
            .getInstance()
            .flush();
}
🚀 REMOVE FROM HOOKS
REMOVE:

ExtentTestManager.setTest()

extent pass/fail

extent scenario creation

from hooks.

Hooks should ONLY manage:

driver

screenshots

ThreadContext

cleanup

🚀 WHY THIS IS BETTER
Formatter receives:
✅ exact cucumber lifecycle
✅ exact execution order
✅ exact step status
✅ same event thread

Hooks are secondary lifecycle layer.

🚀 FINAL ENTERPRISE RESPONSIBILITY
Component	Responsibility
Formatter	ALL extent reporting
Hooks	driver/context
BaseTest	flush
Pages	action logging
Steps	business logging
🚀 YOUR NPE IS HAPPENING BECAUSE
ExtentTest not initialized before step event
Moving extent initialization to:

✅ handleTestCaseStarted
solves it cleanly.


then report logger giving java.lang.NullPointerException: Cannot invoke "com.aventstack.extentreports.ExtentTest.log(com.aventstack.extentreports.Status, String)" because the return value of "framework.reporting.ExtentTestManager.getTest()" is null

That confirms your formatter/plugin and test execution are running on DIFFERENT THREADS.

This is very common with:

TestNG + Cucumber parallel

EventListener plugins

ThreadLocal ExtentTest

🚀 WHY IT HAPPENS
You are using:

ThreadLocal<ExtentTest>
BUT:

Formatter thread != Step execution thread
So:

ExtentTestManager.setTest()
happens in formatter thread.

Then:

ReportLogger.info()
runs in step thread.

Result:

ExtentTestManager.getTest() == null
🚀 ENTERPRISE SOLUTION
DO NOT use formatter/plugin for Extent lifecycle.

With TestNG+Cucumber parallel execution:

✅ Hooks should own Extent lifecycle
NOT formatter.

🚀 BEST PRACTICE ARCHITECTURE
Component	Responsibility
Hooks	create/remove ExtentTest
ReportLogger	step/action logging
Formatter	optional analytics only
Pages	action logs
Steps	business logs
🚀 WHY?
Hooks and step definitions run in SAME THREAD.

Formatter/plugins may not.

🚀 CORRECT ENTERPRISE FLOW
@Before
↓
ExtentTestManager.setTest()

Scenario Steps
↓
ReportLogger.info()

Pages
↓
ReportLogger.info()

@After
↓
pass/fail/screenshot

@AfterSuite
↓
flush
🚀 REMOVE EXTENT FROM FORMATTER
REMOVE:

handleTestCaseStarted()

handleTestStepFinished()

handleTestCaseFinished()

for extent reporting.

Use formatter ONLY for:

analytics

cucumber metadata

custom JSON

dashboards

🚀 ENTERPRISE FIX
✅ ReportingHooks
package framework.hooks;

import com.aventstack.extentreports.ExtentTest;
import framework.reporting.ExtentManager;
import framework.reporting.ExtentTestManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class ReportingHooks {

    @Before(order = 1)
    public void startScenario(
            Scenario scenario
    ) {

        ExtentTest test =
                ExtentManager
                        .getInstance()
                        .createTest(
                                scenario.getName()
                        );

        ExtentTestManager.setTest(test);
    }

    @After(order = 1)
    public void finishScenario(
            Scenario scenario
    ) {

        if (scenario.isFailed()) {

            ExtentTestManager
                    .getTest()
                    .fail("Scenario Failed");

        } else {

            ExtentTestManager
                    .getTest()
                    .pass("Scenario Passed");
        }

        ExtentTestManager.unload();
    }
}
🚀 REPORT LOGGER
✅ Safe Version
package framework.reporting;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public final class ReportLogger {

    private ReportLogger() {}

    public static void info(
            String message
    ) {

        ExtentTest test =
                ExtentTestManager.getTest();

        if (test != null) {

            test.log(
                    Status.INFO,
                    message
            );
        }
    }

    public static void pass(
            String message
    ) {

        ExtentTest test =
                ExtentTestManager.getTest();

        if (test != null) {

            test.pass(message);
        }
    }

    public static void fail(
            String message
    ) {

        ExtentTest test =
                ExtentTestManager.getTest();

        if (test != null) {

            test.fail(message);
        }
    }
}
🚀 STEP LOGGING
Instead of formatter auto-step logging:

Use explicit business logging.

✅ Step
@When("user logs in")
public void login() {

    ReportLogger.info(
            "User logs into application"
    );

    loginPage.login();
}
✅ BasePage
protected void click(By locator) {

    ReportLogger.info(
            "Clicking: " + locator
    );

    getElement(locator).click();
}
🚀 WANT AUTO STEP LOGGING?
Use Hook:

@BeforeStep
public void beforeStep(
Scenario scenario
) {

    ReportLogger.info(
            "Executing step"
    );
}
But cucumber does NOT easily expose exact step text there.

That's why many enterprise frameworks:

manually log business actions

manually log page actions

instead of formatter-based step logging.

🚀 FINAL RECOMMENDATION
✅ REMOVE extent reporting from formatter/plugin
Use:

Hooks for scenario lifecycle

ReportLogger for actions

Pages for UI logs

Steps for business logs

This is the most stable enterprise approach with:
✅ parallel execution
✅ ThreadLocal
✅ TestNG+Cucumber
✅ Selenium Grid
✅ ExtentReports


so no formatter use

You CAN use formatter, but NOT for Extent lifecycle when using:

TestNG + Cucumber + Parallel + ThreadLocal
That combination causes thread mismatch issues.

🚀 ENTERPRISE RECOMMENDATION
✅ Use formatter ONLY for:
cucumber event analytics

timeline

custom json

metrics

retry tracking

execution statistics

custom dashboard

step timing

feature/scenario metadata

❌ DO NOT use formatter for:
ExtentTest creation

Extent step logging

Extent lifecycle

ThreadLocal reporting

because formatter/plugin threads can differ.

🚀 BEST ENTERPRISE ARCHITECTURE
Component	Responsibility
Hooks	driver + extent lifecycle
ReportLogger	extent action logs
Formatter	analytics only
BaseTest	execution
Pages	UI action reporting
Steps	business reporting
🚀 REAL ENTERPRISE FRAMEWORKS
Most mature frameworks:

DO NOT use formatter for Extent

Use hooks + wrapper logger

Use formatter only for cucumber analytics

because:

more stable

thread-safe

easier debugging

easier parallel support

🚀 WHAT YOU SHOULD DO
✅ KEEP FORMATTER
IF you need:

custom cucumber events

dashboards

execution tracking

step duration

retry analytics

✅ REMOVE FROM FORMATTER
Remove:

ExtentManager usage

ExtentTestManager usage

Extent step logging

🚀 IDEAL ARCHITECTURE
Hooks
@Before
create extent test

init driver

init ThreadContext

Pages
ReportLogger.info(...)
Steps
ReportLogger.info(...)
Hooks After
screenshot

pass/fail

cleanup

Formatter
ONLY:

TestCaseStarted
TestStepFinished
TestRunFinished
for:

analytics

execution timing

dashboard

metrics

🚀 IF YOU REALLY WANT AUTO STEP LOGGING
Then:

DON'T use ThreadLocal ExtentTest

use centralized synchronized reporting model

But that becomes much more complex.

Most enterprise teams avoid it.

🚀 MY RECOMMENDATION FOR YOUR FRAMEWORK
✅ DO THIS
Use hooks for:
extent lifecycle

screenshots

pass/fail

Use ReportLogger for:
business logs

UI actions

Use formatter for:
analytics only

This is the cleanest and most scalable design.


ok let implement csv reporting with runtime,status,scenarioname, and some text stored from driver.gettext()

You can build lightweight enterprise CSV reporting without formatter.

This is much more stable for:

parallel execution

custom reporting

CI/CD

data export

dashboards

🚀 REPORT REQUIREMENT
You want:

Column	Example
Runtime	12 sec
Status	PASSED
Scenario Name	Login validation
Custom Text	Welcome Admin
🚀 ENTERPRISE DESIGN
We will create:

framework
├── reporting
│     ├── CSVReportManager.java
│     ├── CSVReportWriter.java
│     └── ReportLogger.java
🚀 STEP 1 — Create CSVReportManager
✅ CSVReportManager.java
package framework.reporting;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public final class CSVReportManager {

    private static final String REPORT_PATH =
            "reports/execution-report.csv";

    private static boolean initialized = false;

    private CSVReportManager() {}

    public synchronized static void initializeReport() {

        if (initialized) {
            return;
        }

        try {

            File reportFile =
                    new File(REPORT_PATH);

            File parent =
                    reportFile.getParentFile();

            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            FileWriter writer =
                    new FileWriter(reportFile, false);

            writer.write(
                    "Scenario Name,Status,Runtime(seconds),Captured Text\n"
            );

            writer.close();

            initialized = true;

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to initialize CSV report",
                    e
            );
        }
    }

    public synchronized static void writeRow(
            String scenarioName,
            String status,
            long runtime,
            String capturedText
    ) {

        try (FileWriter writer =
                     new FileWriter(REPORT_PATH, true)) {

            writer.write(
                    String.format(
                            "\"%s\",\"%s\",\"%d\",\"%s\"%n",
                            scenarioName,
                            status,
                            runtime,
                            capturedText
                    )
            );

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to write CSV report",
                    e
            );
        }
    }
}
🚀 STEP 2 — Store Runtime + Text
Use TestContext.

✅ TestContext additions
private long startTime;

public long getStartTime() {
return startTime;
}

public void setStartTime(long startTime) {
this.startTime = startTime;
}
🚀 STEP 3 — ReportingHooks
✅ ReportingHooks.java
package framework.hooks;

import framework.context.TestContext;
import framework.reporting.CSVReportManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class ReportingHooks {

    @Before(order = 1)
    public void beforeScenario(
            Scenario scenario
    ) {

        CSVReportManager.initializeReport();

        TestContext.getInstance()
                .setStartTime(
                        System.currentTimeMillis()
                );
    }

    @After(order = 1)
    public void afterScenario(
            Scenario scenario
    ) {

        long endTime =
                System.currentTimeMillis();

        long runtime =
                (endTime -
                 TestContext.getInstance()
                         .getStartTime()) / 1000;

        String capturedText =
                String.valueOf(
                        TestContext.getInstance()
                                .getAttribute(
                                        "capturedText"
                                )
                );

        CSVReportManager.writeRow(
                scenario.getName(),
                scenario.getStatus().name(),
                runtime,
                capturedText
        );
    }
}
🚀 STEP 4 — Store Runtime Data
Anywhere in pages/steps:

✅ Example
String text =
dashboardPage.getWelcomeText();

TestContext.getInstance()
.setAttribute(
"capturedText",
text
);
🚀 STEP 5 — Example Page
public String getWelcomeText() {

    String text =
            getText(welcomeMessage);

    logger.info(
            "Captured welcome text: {}",
            text
    );

    return text;
}
🚀 GENERATED CSV
Scenario Name,Status,Runtime(seconds),Captured Text
Login validation,PASSED,5,Welcome Admin
Checkout validation,FAILED,12,Payment Failed
🚀 ENTERPRISE IMPROVEMENTS
Later you can add:

Field	Example
Browser	chrome
Environment	qa
Feature	Login
Dataset	dataset1
Thread	12
Build Number	Jenkins-45
Screenshot	path
🚀 ADVANCED ENTERPRISE VERSION
Add:

DriverContext.get("browser")
into CSV.

🚀 EXAMPLE FINAL REPORT
Feature,Scenario,Browser,Status,Runtime,Message
Login,Valid Login,chrome,PASSED,5,Welcome Admin
🚀 WHY THIS APPROACH IS GOOD
✅ thread-safe
✅ lightweight
✅ CI friendly
✅ Excel compatible
✅ dashboard friendly
✅ PowerBI/Tableau friendly
✅ no formatter complexity
✅ no extent dependency

🚀 BEST PRACTICE
Store custom values in:

TestContext
NOT global variables.

Because:

thread-safe

scenario-scoped

parallel-safe

This is the correct enterprise design.


should I use wraper on WebElement or use it as it is

For an enterprise Selenium framework:

✅ BEST PRACTICE
Use:

Selenium WebElement internally

Your own wrapper methods at framework level

NOT custom WrappedWebElement classes everywhere.

🚀 RECOMMENDED APPROACH
✅ DO THIS
click(locator);

type(locator, text);

getText(locator);

isDisplayed(locator);
inside BasePage.

❌ AVOID THIS
CustomWebElement button =
find(locator);

button.safeClick();
button.smartWait();
button.highlight();
This becomes:

overengineered

hard to debug

hard to maintain

Selenium API duplication

🚀 ENTERPRISE FRAMEWORKS USUALLY DO
Thin Wrapper Layer
Example:

protected void click(By locator)
NOT:

FrameworkWebElement
🚀 WHY WRAPPER METHODS ARE BETTER
Wrapper Methods	Wrapped Element Class
simple	overengineered
maintainable	complex
scalable	harder debugging
clean logs	object chaining mess
easier waits	duplicate selenium
stable	stale element issues
🚀 YOUR CURRENT DESIGN IS GOOD
You already have:

protected void click(By locator)

protected void type(By locator)

protected String getText(By locator)
This is the correct enterprise direction.

🚀 ENTERPRISE IMPROVEMENT
Add:

logging

retry

waits

screenshots

highlighting

JS fallback

inside BasePage methods.

✅ Example Enterprise Click
protected void click(By locator) {

    logger.info(
            "Clicking element: {}",
            locator
    );

    try {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(locator)
        ).click();

    } catch (Exception e) {

        logger.warn(
                "Normal click failed. Using JS click."
        );

        clickJS(locator);
    }
}
🚀 WHY THIS IS BETTER
Your framework controls:

waits

retries

logging

reporting

screenshots

fallback logic

WITHOUT replacing Selenium architecture.

🚀 WHEN CUSTOM WRAPPER IS OK
ONLY if you need:

AI healing

advanced telemetry

self-healing locators

shadow DOM abstraction

custom DSL

Otherwise unnecessary.

🚀 ENTERPRISE STANDARD STRUCTURE
BasePage
click()
type()
select()
hover()
scroll()
waitFor()
jsClick()
Pages
login(username, password)
searchProduct(product)
checkout()
Steps
Given user logs in
🚀 DO NOT EXPOSE WebElement MUCH
Prefer:

✅ GOOD
loginPage.clickLogin();
❌ BAD
loginPage.loginButton().click();
because:

breaks abstraction

exposes selenium details

harder maintenance

🚀 MY RECOMMENDATION FOR YOUR FRAMEWORK
✅ Use:
By locators
BasePage wrapper methods
This is:

clean

enterprise-grade

scalable

maintainable

🚀 FINAL RECOMMENDED DESIGN
BasePage
protected void click(By locator)

protected void type(By locator)

protected String getText(By locator)

protected boolean isDisplayed(By locator)
LoginPage
public void login(
String user,
String pass
)
NO custom WebElement wrapper class
You do NOT need it for your framework maturity level.

Your current architecture is already moving in the correct enterprise direction.


ok write useful methods for browser automation to put in base page

package pages;

import framework.constants.ConstantValues;
import framework.driver.factory.DriverFactory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {

    private static final Logger logger =
            LogManager.getLogger(BasePage.class);

    protected final WebDriver driver;

    protected final WebDriverWait wait;

    protected final JavascriptExecutor js;

    protected final Actions actions;

    protected BasePage() {

        this.driver = DriverFactory.getDriver();

        this.wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(
                                FrameworkConstants.EXPLICIT_WAIT
                        )
                );

        this.js =
                (JavascriptExecutor) driver;

        this.actions =
                new Actions(driver);
    }

    /* =========================================================
                       ELEMENT METHODS
       ========================================================= */

    protected WebElement getElement(By locator) {

        logger.info("Finding element: {}", locator);

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    protected List<WebElement> getElements(By locator) {

        logger.info("Finding elements: {}", locator);

        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)
        );
    }

    protected boolean isDisplayed(By locator) {

        try {

            return getElement(locator).isDisplayed();

        } catch (Exception e) {

            logger.warn("Element not displayed: {}", locator);

            return false;
        }
    }

    protected boolean isEnabled(By locator) {

        try {

            return getElement(locator).isEnabled();

        } catch (Exception e) {

            return false;
        }
    }

    protected boolean isSelected(By locator) {

        try {

            return getElement(locator).isSelected();

        } catch (Exception e) {

            return false;
        }
    }

    /* =========================================================
                           CLICK METHODS
       ========================================================= */

    protected void click(By locator) {

        logger.info("Clicking element: {}", locator);

        try {

            wait.until(
                    ExpectedConditions.elementToBeClickable(locator)
            ).click();

        } catch (Exception e) {

            logger.warn(
                    "Normal click failed. Trying JS click."
            );

            clickJS(locator);
        }
    }

    protected void doubleClick(By locator) {

        logger.info("Double clicking: {}", locator);

        actions.doubleClick(
                getElement(locator)
        ).perform();
    }

    protected void rightClick(By locator) {

        logger.info("Right clicking: {}", locator);

        actions.contextClick(
                getElement(locator)
        ).perform();
    }

    protected void clickJS(By locator) {

        logger.info("JS clicking: {}", locator);

        js.executeScript(
                "arguments[0].click();",
                getElement(locator)
        );
    }

    /* =========================================================
                            TEXT METHODS
       ========================================================= */

    protected void type(By locator, String text) {

        logger.info(
                "Typing '{}' into {}",
                text,
                locator
        );

        WebElement element =
                getElement(locator);

        element.clear();

        element.sendKeys(text);
    }

    protected void append(By locator, String text) {

        logger.info(
                "Appending '{}' into {}",
                text,
                locator
        );

        getElement(locator)
                .sendKeys(text);
    }

    protected String getText(By locator) {

        String text =
                getElement(locator).getText();

        logger.info(
                "Text from {} : {}",
                locator,
                text
        );

        return text;
    }

    protected String getAttribute(
            By locator,
            String attribute
    ) {

        return getElement(locator)
                .getAttribute(attribute);
    }

    /* =========================================================
                         DROPDOWN METHODS
       ========================================================= */

    protected void selectByVisibleText(
            By locator,
            String text
    ) {

        logger.info(
                "Selecting '{}' from {}",
                text,
                locator
        );

        new Select(getElement(locator))
                .selectByVisibleText(text);
    }

    protected void selectByValue(
            By locator,
            String value
    ) {

        new Select(getElement(locator))
                .selectByValue(value);
    }

    protected void selectByIndex(
            By locator,
            int index
    ) {

        new Select(getElement(locator))
                .selectByIndex(index);
    }

    /* =========================================================
                            WAIT METHODS
       ========================================================= */

    protected void waitForVisible(By locator) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    protected void waitForClickable(By locator) {

        wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    protected void waitForInvisibility(By locator) {

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }

    protected void hardWait(long seconds) {

        try {

            Thread.sleep(seconds * 1000);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }

    /* =========================================================
                        SCROLL METHODS
       ========================================================= */

    protected void scrollIntoView(By locator) {

        logger.info(
                "Scrolling to: {}",
                locator
        );

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                getElement(locator)
        );
    }

    protected void scrollToBottom() {

        js.executeScript(
                "window.scrollTo(0,document.body.scrollHeight)"
        );
    }

    protected void scrollToTop() {

        js.executeScript(
                "window.scrollTo(0,0)"
        );
    }

    /* =========================================================
                        ACTION METHODS
       ========================================================= */

    protected void hover(By locator) {

        logger.info("Hovering on: {}", locator);

        actions.moveToElement(
                getElement(locator)
        ).perform();
    }

    protected void dragAndDrop(
            By source,
            By target
    ) {

        logger.info(
                "Dragging {} to {}",
                source,
                target
        );

        actions.dragAndDrop(
                getElement(source),
                getElement(target)
        ).perform();
    }

    /* =========================================================
                         ALERT METHODS
       ========================================================= */

    protected void acceptAlert() {

        wait.until(
                ExpectedConditions.alertIsPresent()
        ).accept();
    }

    protected void dismissAlert() {

        wait.until(
                ExpectedConditions.alertIsPresent()
        ).dismiss();
    }

    protected String getAlertText() {

        return wait.until(
                ExpectedConditions.alertIsPresent()
        ).getText();
    }

    /* =========================================================
                        WINDOW METHODS
       ========================================================= */

    protected void switchToWindow(int index) {

        List<String> windows =
                driver.getWindowHandles()
                        .stream()
                        .toList();

        driver.switchTo()
                .window(windows.get(index));
    }

    protected void switchToFrame(By locator) {

        wait.until(
                ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator)
        );
    }

    protected void switchToDefaultContent() {

        driver.switchTo().defaultContent();
    }

    /* =========================================================
                        PAGE METHODS
       ========================================================= */

    protected String getPageTitle() {

        return driver.getTitle();
    }

    protected String getCurrentUrl() {

        return driver.getCurrentUrl();
    }

    protected void refreshPage() {

        driver.navigate().refresh();
    }

    protected void navigateBack() {

        driver.navigate().back();
    }

    protected void navigateForward() {

        driver.navigate().forward();
    }

    /* =========================================================
                      JAVASCRIPT METHODS
       ========================================================= */

    protected void jsType(
            By locator,
            String value
    ) {

        js.executeScript(
                "arguments[0].value=arguments[1]",
                getElement(locator),
                value
        );
    }

    protected void highlight(By locator) {

        js.executeScript(
                "arguments[0].style.border='3px solid red'",
                getElement(locator)
        );
    }

    /* =========================================================
                         SCREENSHOT
       ========================================================= */

    protected byte[] takeScreenshot() {

        return ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.BYTES);
    }
}

what else we should improve

Because every Java class already inherits:

Object.wait()
Your method name:

private static WebDriverWait wait()
conflicts with Object.wait().

✅ FIX
Rename method to something meaningful.

Best enterprise naming:

getWait()
✅ Correct Version
package framework.utils;

import framework.constants.ConstantValues;
import framework.driver.factory.DriverFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public final class WaitUtils {

    private WaitUtils() {}

    private static WebDriverWait getWait() {

        return new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(
                        FrameworkConstants.EXPLICIT_WAIT
                )
        );
    }

    public static WebElement waitForVisible(
            By locator
    ) {

        return getWait().until(
                ExpectedConditions
                        .visibilityOfElementLocated(locator)
        );
    }

    public static WebElement waitForClickable(
            By locator
    ) {

        return getWait().until(
                ExpectedConditions
                        .elementToBeClickable(locator)
        );
    }
}
🚀 EVEN BETTER ENTERPRISE VERSION
Avoid creating new WebDriverWait repeatedly.

✅ Optimized
package framework.utils;

import framework.constants.ConstantValues;
import framework.driver.factory.DriverFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public final class WaitUtils {

    private WaitUtils() {}

    public static WebDriverWait getWait() {

        return new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(
                        FrameworkConstants.EXPLICIT_WAIT
                )
        );
    }

    public static WebElement waitForVisible(
            By locator
    ) {

        return getWait().until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    public static WebElement waitForClickable(
            By locator
    ) {

        return getWait().until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }
}
🚀 WHY getWait() IS BETTER
Cleaner:

WaitUtils.getWait()
vs

WaitUtils.wait()
and avoids Java inheritance conflicts.


I am using this package tests;

import framework.constants.ConstantValues;
import framework.context.TestContext;
import framework.driver.context.DriverContext;
import framework.driver.factory.DriverFactory;
import framework.reporting.ExtentManager;
import framework.utils.JSONHelper;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import io.cucumber.testng.TestNGCucumberRunner;
import org.testng.annotations.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BaseTest {

    private final TestNGCucumberRunner runner = new TestNGCucumberRunner(this.getClass());

    @BeforeMethod(alwaysRun = true)
    public void setup(Object[] args) {
        if (args == null || args.length == 0) {
            return;
        }
        Map<String, String> browserContext = (Map<String, String>) args[0];
        DriverContext.setAll(browserContext);
        DriverFactory.initDriver();
    }

    @Test(dataProvider = "scenarioProvider")
    public void scenario(Map<String, String> browserContext, PickleWrapper pickleWrapper, FeatureWrapper featureWrapper) {
        runner.runScenario(pickleWrapper.getPickle());
    }

    @DataProvider(name = "browserContext", parallel = true)
    public Object[][] browserContext() {
        List<Map<String, String>> browsers = JSONHelper.jsonFileToListOfMaps(FrameworkConstants.CONFIG_PATH);
        if (browsers == null || browsers.isEmpty()) {
            browsers = List.of(defaultBrowserContext());
        }
        return browsers.stream().map(browser -> new Object[]{browser}).toArray(Object[][]::new);
    }

    private Map<String, String>
    defaultBrowserContext() {
        Map<String, String> map = new HashMap<>();
        map.put("env", "qa");
        map.put("browser", "chrome");
        map.put("remote", "false");
        map.put("headless", "false");
        return map;
    }

    @DataProvider(name = "scenarioProvider", parallel = true)
    public Object[][] scenarioProvider() {
        Object[][] browsers = browserContext();
        Object[][] scenarios = runner.provideScenarios();
        int size = browsers.length * scenarios.length;
        Object[][] result = new Object[size][3];
        int index = 0;
        for (Object[] browser : browsers) {
            for (Object[] scenario : scenarios) {
                result[index][0] = browser[0];
                result[index][1] = scenario[0];
                result[index][2] = scenario[1];
                index++;
            }
        }
        return result;
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        DriverFactory.quitDriver();
        DriverContext.clear();
        TestContext.unload();
    }

    @AfterClass(alwaysRun = true)
    public void flushReport() {
        ExtentManager.getInstance().flush();
        runner.finish();

    }

}

for data driven testing which is better testng or bdd with testng

For enterprise automation, the best approach is usually:

✅ BDD (Cucumber) + TestNG Hybrid
NOT pure TestNG data provider everywhere.

But the correct answer depends on the type of testing.

🚀 SHORT ANSWER
Use Case	Best Choice
Business readable automation	BDD + TestNG
Massive technical data-driven testing	TestNG
API heavy validation	TestNG
UI workflow automation	BDD + TestNG
5000+ combinations	TestNG
Enterprise hybrid framework	BDD + TestNG
🚀 MY RECOMMENDATION FOR YOUR FRAMEWORK
Based on your architecture and goals:

✅ Use:

BDD + TestNG Hybrid Framework
Because you want:

enterprise framework

readable scenarios

reusable steps

reporting

runtime data

XML/CSV/Excel/JSON

scalable architecture

That is exactly where hybrid works best.

🚀 WHY PURE TESTNG IS NOT ENOUGH
Pure TestNG:

@Test(dataProvider = "loginData")
public void loginTest(...)
Problems at scale:

❌ unreadable business flow
❌ huge methods
❌ difficult maintenance
❌ duplicate flows
❌ weak reporting readability
❌ business team cannot understand

Good for:

API

calculations

backend validation

huge matrix testing

NOT best for enterprise UI workflow testing.

🚀 WHY PURE BDD ALSO FAILS
Pure BDD with Scenario Outline:

Examples:
| user | pass |
| a    | b    |
Problems:

❌ terrible for 500+ datasets
❌ feature files become huge
❌ slow execution
❌ impossible maintenance
❌ not dynamic enough

🚀 BEST ENTERPRISE APPROACH
✅ HYBRID MODEL
Use:

1️⃣ BDD for workflow
Scenario: Login validation
2️⃣ Runtime data injection
NOT Examples table.

Instead:

@DataDriven
@DataClass=TestData

Scenario: Login validation
Then dynamically expand scenarios from:

XML

CSV

Excel

DB

API

inside scenarioProvider.

🚀 THIS IS ENTERPRISE LEVEL
Large companies use:

BDD = workflow layer
TestNG = execution engine
Custom Data Engine = runtime datasets
NOT Scenario Outline for huge datasets.

🚀 BEST ARCHITECTURE
✅ Small datasets (<20)
Use:

Scenario Outline
Good for:

readability

documentation

demos

✅ Medium datasets (20–500)
Use:

@DataDriven
with runtime injection.

BEST for enterprise UI.

✅ Huge datasets (5000+)
Use:

pure TestNG

API-level validation

DB validation

headless execution

NOT UI automation.

UI with 5000 datasets is usually wrong strategy.

🚀 YOUR IDEAL FRAMEWORK
You are already close to best enterprise architecture:

Cucumber
+
TestNG
+
Runtime Data Provider
+
Custom Scenario Expansion
+
ThreadLocal Context
This is VERY strong architecture.

🚀 WHAT I RECOMMEND YOU IMPLEMENT
✅ FINAL DESIGN
1️⃣ Normal Scenarios
Scenario: Login
Runs once.

2️⃣ Small Example Scenarios
Scenario Outline: Login

Examples:
| username |
Good for few datasets.

3️⃣ Enterprise Data Driven
@DataDriven
@DataClass=TestData

Scenario: Login validation
Runtime expansion from:

XML

CSV

Excel

JSON

inside scenarioProvider().

BEST approach.

🚀 WHY THIS IS POWERFUL
You get:

✅ readable BDD
✅ scalable execution
✅ dynamic runtime data
✅ no giant feature files
✅ reusable datasets
✅ parallel execution
✅ centralized data control
✅ enterprise reporting

🚀 FINAL VERDICT
✅ BEST FOR ENTERPRISE UI AUTOMATION
BDD + TestNG + Runtime Data Injection
NOT:

pure Scenario Outline

pure TestNG everywhere

🚀 YOUR FRAMEWORK IS MOVING IN RIGHT DIRECTION
You are already designing:

enterprise hybrid automation framework
which is the correct advanced architecture.


separate runner class for data driven like 3️⃣ Enterprise Data Driven and normal flow

Yes — this is actually the BEST enterprise design.

Instead of mixing:

normal scenarios

scenario outline

runtime data driven

inside one runner,

create:

✅ Separate Runner Classes
This gives:

cleaner execution

easier CI/CD

better tagging

parallel control

selective execution

scalable architecture

🚀 RECOMMENDED ENTERPRISE STRUCTURE
runners
├── RegressionRunner
├── SmokeRunner
├── DataDrivenRunner
├── APIRegressionRunner
├── UITestRunner
└── ParallelRunner
🚀 BEST DESIGN FOR YOU
✅ 1️⃣ Normal Flow Runner
For:

smoke

sanity

business scenarios

small examples

📁 NormalRunner.java
package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features = "src/test/resources/features",
glue = {
"steps",
"framework.hooks"
},
plugin = {
"pretty",
"html:reports/cucumber.html"
},
tags = "not @DataDriven"
)
public class NormalRunner
extends BaseTest {
}
🚀 2️⃣ Enterprise Data Driven Runner
For:

XML

CSV

Excel

JSON

runtime scenario expansion

📁 DataDrivenRunner.java
package runners;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features = "src/test/resources/features",
glue = {
"steps",
"framework.hooks"
},
plugin = {
"pretty",
"html:reports/data-driven.html"
},
tags = "@DataDriven"
)
public class DataDrivenRunner
extends BaseTest {
}
🚀 WHY THIS IS BEST
Because your scenarioProvider() logic becomes cleaner.

✅ Normal Runner
Runs:

Scenario: Login
once only.

✅ DataDriven Runner
Expands dynamically:

@DataDriven
@DataClass=TestData

Scenario: Login validation
into:

Scenario[1]
Scenario[2]
Scenario[3]
...
Scenario[500]
runtime generated.

🚀 HUGE ADVANTAGE
You avoid:

❌ giant conditional logic
❌ mixed execution flow
❌ slow normal runs
❌ complex provider logic

🚀 BEST ENTERPRISE IMPLEMENTATION
✅ BaseTest
Keep ONLY:

setup
cleanup
browser context
driver lifecycle
✅ DataDrivenBaseTest
Separate:

public abstract class DataDrivenBaseTest
extends BaseTest
This class handles:

dataset expansion

runtime examples

dataset injection

🚀 ENTERPRISE HIERARCHY
BaseTest
│
├── NormalRunner
│
└── DataDrivenBaseTest
│
└── DataDrivenRunner
🚀 BEST IMPLEMENTATION
✅ BaseTest
public abstract class BaseTest {
}
ONLY:

browser setup

teardown

cucumber execution

✅ DataDrivenBaseTest
public abstract class DataDrivenBaseTest
extends BaseTest {
}
Contains:

runtime data expansion

dataset loading

scenario duplication

🚀 ENTERPRISE FLOW
Normal Execution
Feature
→ Scenario
→ Execute once
Data Driven Execution
Feature
→ Scenario
→ Load datasets
→ Clone scenario
→ Execute multiple times
🚀 THIS IS HOW LARGE FRAMEWORKS WORK
Big enterprise frameworks separate:

Layer	Responsibility
Runner	execution type
Provider	data generation
Context	runtime state
Hooks	lifecycle
Pages	UI logic
🚀 EXAMPLE DATA DRIVEN FEATURE
@DataDriven
@DataClass=TestData

Scenario: Login validation

Given user loads current dataset
When user login
Then dashboard should display
NO Examples table needed.

🚀 RUNTIME ENGINE
DataDrivenRunner internally expands:

TestData[0]
TestData[1]
TestData[2]
...
🚀 FINAL RECOMMENDATION
✅ USE
NormalRunner
+
DataDrivenRunner
NOT one mixed runner.

This is the cleanest enterprise architecture.


DataDrivenBaseTest

🚀 Enterprise DataDrivenBaseTest
Goal:

Separate:

normal execution

enterprise runtime data-driven execution

cleanly.

🚀 FINAL ARCHITECTURE
BaseTest
│
├── NormalRunner
│
└── DataDrivenBaseTest
│
└── DataDrivenRunner
🚀 RESPONSIBILITY
✅ BaseTest
ONLY:

driver lifecycle

browser context

cucumber execution

cleanup

✅ DataDrivenBaseTest
ONLY:

dataset expansion

runtime dataset injection

data-driven scenario cloning

🚀 STEP 1 — Create DataDrivenBaseTest
📁
tests/DataDrivenBaseTest.java
✅ DataDrivenBaseTest.java
package tests;

import framework.dataprovider.DataLoader;
import framework.context.TestContext;

import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public abstract class DataDrivenBaseTest
extends BaseTest {

    @Override
    @Test(dataProvider = "dataDrivenScenarioProvider")
    public void scenario(
            Map<String, String> browserContext,
            PickleWrapper pickleWrapper,
            FeatureWrapper featureWrapper
    ) {

        super.scenario(
                browserContext,
                pickleWrapper,
                featureWrapper
        );
    }

    @DataProvider(
            name = "dataDrivenScenarioProvider",
            parallel = true
    )
    public Object[][] dataDrivenScenarioProvider() {

        Object[][] browsers =
                browserContext();

        Object[][] scenarios =
                getRunner()
                        .provideScenarios();

        List<Object[]> finalData =
                new ArrayList<>();

        for (Object[] browser : browsers) {

            for (Object[] scenario : scenarios) {

                PickleWrapper pickle =
                        (PickleWrapper) scenario[0];

                boolean isDataDriven =
                        isDataDrivenScenario(
                                pickle
                        );

                if (!isDataDriven) {

                    finalData.add(
                            new Object[]{
                                    browser[0],
                                    scenario[0],
                                    scenario[1]
                            }
                    );

                    continue;
                }

                Class<?> dataClass =
                        resolveDataClass(
                                pickle
                        );

                List<?> datasets =
                        DataLoader.loadTestData(
                                dataClass
                        );

                for (Object dataset : datasets) {

                    finalData.add(
                            new Object[]{
                                    browser[0],
                                    scenario[0],
                                    scenario[1],
                                    dataset
                            }
                    );
                }
            }
        }

        return finalData.toArray(
                new Object[0][0]
        );
    }

    private boolean isDataDrivenScenario(
            PickleWrapper pickle
    ) {

        return pickle.getPickle()
                .getTags()
                .stream()
                .anyMatch(tag ->
                        tag.equalsIgnoreCase(
                                "@DataDriven"
                        )
                );
    }

    private Class<?> resolveDataClass(
            PickleWrapper pickle
    ) {

        String className =
                pickle.getPickle()
                        .getTags()
                        .stream()
                        .filter(tag ->
                                tag.startsWith(
                                        "@DataClass="
                                )
                        )
                        .findFirst()
                        .map(tag ->
                                tag.replace(
                                        "@DataClass=",
                                        ""
                                )
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "No @DataClass tag found"
                                )
                        );

        try {

            return Class.forName(
                    "models." + className
            );

        } catch (ClassNotFoundException e) {

            throw new RuntimeException(
                    "Unable to load class: "
                            + className,
                    e
            );
        }
    }
}
🚀 STEP 2 — Update BaseTest
Need protected getter for runner.

✅ BaseTest.java
Add:

protected TestNGCucumberRunner getRunner() {
return runner;
}
🚀 STEP 3 — DataDrivenRunner
📁
runners/DataDrivenRunner.java
✅ DataDrivenRunner.java
package runners;

import io.cucumber.testng.CucumberOptions;

import tests.DataDrivenBaseTest;

@CucumberOptions(
features =
"src/test/resources/features",

        glue = {
                "steps",
                "framework.hooks"
        },

        plugin = {
                "pretty",
                "html:reports/data-driven.html"
        },

        tags = "@DataDriven"
)
public class DataDrivenRunner
extends DataDrivenBaseTest {
}
🚀 STEP 4 — Feature Example
@DataDriven
@DataClass=TestData

Scenario: Login validation

Given user loads current dataset

When user login

Then dashboard should display
🚀 STEP 5 — Dataset Access in Steps
Inside step:

TestData data =
TestContext.getInstance()
.get(
"dataset",
TestData.class
);
🚀 IMPORTANT
Need to inject dataset into TestContext.

✅ UPDATE scenario()
@Override
@Test(dataProvider = "dataDrivenScenarioProvider")
public void scenario(
Map<String, String> browserContext,
PickleWrapper pickleWrapper,
FeatureWrapper featureWrapper,
Object dataset
) {

    TestContext.getInstance()
            .set(
                    "dataset",
                    dataset
            );

    super.scenario(
            browserContext,
            pickleWrapper,
            featureWrapper
    );
}
🚀 RESULT
Scenario:
@DataDriven
@DataClass=TestData
XML:
<dataset>
<username>admin</username>
</dataset>

<dataset>
    <username>user</username>
</dataset>
Runtime Expansion:
Scenario[1] -> admin
Scenario[2] -> user
Automatically.

🚀 HUGE ADVANTAGES
✅ no giant Examples table
✅ scalable
✅ runtime datasets
✅ reusable data
✅ parallel safe
✅ enterprise clean architecture
✅ feature files stay readable
✅ supports XML/CSV/Excel/JSON

🚀 NEXT BEST STEP
Implement:

Generic DataLoader Engine
supporting:

XML

CSV

Excel

JSON

DB

API

with:

DataLoader.loadTestData(Class<T>)

private String dataFileName(
PickleWrapper pickle
) {

        return pickle.getPickle()
                .getTags()
                .stream()
                .anyMatch(tag ->
                        tag.equalsIgnoreCase(
                                "@DataFile"
                        )
                );
    }

Your method is incorrect because:

anyMatch()
returns:

boolean
But your method return type is:

String
✅ Correct Enterprise Implementation
You need:

find tag starting with @DataFile=

extract filename

return filename

✅ Correct Code
private String dataFileName(
PickleWrapper pickle
) {

    return pickle.getPickle()
            .getTags()
            .stream()
            .filter(tag ->
                    tag.startsWith(
                            "@DataFile="
                    )
            )
            .findFirst()
            .map(tag ->
                    tag.replace(
                            "@DataFile=",
                            ""
                    )
            )
            .orElseThrow(() ->
                    new RuntimeException(
                            "No @DataFile tag found"
                    )
            );
}
🚀 Usage
Feature:

@DataDriven
@DataClass=TestData
@DataFile=LoginData.xml

Scenario: Login validation
🚀 Result
Returns:

LoginData.xml
🚀 EVEN BETTER (Enterprise Recommended)
Make generic reusable tag parser utility.

✅ TagUtils.java
package framework.utils;

import io.cucumber.testng.PickleWrapper;

public final class TagUtils {

    private TagUtils() {}

    public static String getTagValue(
            PickleWrapper pickle,
            String tagKey
    ) {

        return pickle.getPickle()
                .getTags()
                .stream()
                .filter(tag ->
                        tag.startsWith(
                                tagKey + "="
                        )
                )
                .findFirst()
                .map(tag ->
                        tag.replace(
                                tagKey + "=",
                                ""
                        )
                )
                .orElse(null);
    }
}
🚀 Usage
String dataFile =
TagUtils.getTagValue(
pickle,
"@DataFile"
);
🚀 SUPER CLEAN
Also works for:

@DataClass=TestData
@DataSource=xml
@Env=qa
@Module=payments
Usage:

TagUtils.getTagValue(pickle, "@Env");
This is proper enterprise reusable design.


I created BaseTest and 2 runners in Datadrivenrunner I override @Test but Object[][] scenarios =
getRunner()
.provideScenarios(); is giving null

package tests;

import framework.constants.ConstantValues;
import framework.context.TestContext;
import framework.context.DriverContext;
import framework.driver.factory.DriverFactory;
import framework.reporting.ExtentManager;
import framework.utils.JSONHelper;

import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import io.cucumber.testng.TestNGCucumberRunner;

import org.testng.annotations.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class BaseTest {
protected abstract Class<?> getRunnerClass();
private TestNGCucumberRunner runner;
protected TestNGCucumberRunner getRunner() {
if (runner == null) {
runner =
new TestNGCucumberRunner(
getRunnerClass()
);
}

        return runner;
    }

    @BeforeClass(alwaysRun = true)
    public void beforeClass() {

        runner =
                new TestNGCucumberRunner(
                        this.getClass()
                );
    }

    @BeforeMethod(alwaysRun = true)
    @SuppressWarnings("unchecked")
    public void setup(Object[] args) {

        if (args == null || args.length == 0) {
            return;
        }

        Map<String, String> browserContext =
                (Map<String, String>) args[0];

        DriverContext.setAll(browserContext);

        DriverFactory.initDriver();
    }

    @Test(dataProvider = "scenarioProvider")
    public void scenario(
            Map<String, String> browserContext,
            PickleWrapper pickleWrapper,
            FeatureWrapper featureWrapper
    ) {

        runner.runScenario(
                pickleWrapper.getPickle()
        );
    }

    @DataProvider(
            name = "browserContext",
            parallel = true
    )
    public Object[][] browserContext() {

        List<Map<String, String>> browsers =
                JSONHelper.jsonFileToListOfMaps(
                        FrameworkConstants.CONFIG_PATH
                );

        if (browsers == null || browsers.isEmpty()) {

            browsers =
                    List.of(
                            defaultBrowserContext()
                    );
        }

        return browsers.stream()
                .map(browser ->
                        new Object[]{browser}
                )
                .toArray(Object[][]::new);
    }

    private Map<String, String>
    defaultBrowserContext() {

        Map<String, String> map =
                new HashMap<>();

        map.put("env", "qa");

        map.put("browser", "chrome");

        map.put("remote", "false");

        map.put("headless", "false");

        return map;
    }


    @DataProvider(
            name = "scenarioProvider",
            parallel = true
    )
    public Object[][] scenarioProvider() {

        Object[][] browsers =
                browserContext();

        Object[][] scenarios =
                runner.provideScenarios();

        Object[][] result =
                new Object[
                        browsers.length * scenarios.length
                        ][3];

        int index = 0;

        for (Object[] browser : browsers) {

            for (Object[] scenario : scenarios) {

                result[index++] =
                        new Object[]{

                                browser[0],

                                scenario[0],

                                scenario[1]
                        };
            }
        }

        return result;
    }


    @AfterMethod(alwaysRun = true)
    public void cleanup() {

        DriverFactory.quitDriver();

        DriverContext.clear();

        TestContext.unload();
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {

        if (runner != null) {

            runner.finish();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {

        ExtentManager
                .getInstance()
                .flush();
    }
}

package runners;

import framework.utils.DataLoader;
import framework.utils.TagUtils;
import io.cucumber.testng.CucumberOptions;

import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import framework.base.BaseTest;
import tests.DataDrivenBaseTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@CucumberOptions(
features =
"src/test/resources/features",

        glue = {
                "steps",
                "framework.hooks"
        },

        plugin = {
                "pretty",
                "html:reports/data-driven.html"
        },

        tags = "@DataDriven"
)
public class DataDrivenRunner
extends BaseTest {

    @Override
    protected Class<?> getRunnerClass() {

        return DataDrivenRunner.class;
    }

    @Override
    @Test(dataProvider = "dataDrivenScenarioProvider")
    public void scenario(
            Map<String, String> browserContext,
            PickleWrapper pickleWrapper,
            FeatureWrapper featureWrapper
    ) {

        super.scenario(
                browserContext,
                pickleWrapper,
                featureWrapper
        );
    }

    @DataProvider(
            name = "dataDrivenScenarioProvider",
            parallel = true
    )
    public Object[][] dataDrivenScenarioProvider() {

        Object[][] browsers =
                browserContext();

        Object[][] scenarios =
                getRunner()
                        .provideScenarios();

        List<Object[]> finalData =
                new ArrayList<>();

        for (Object[] browser : browsers) {

            for (Object[] scenario : scenarios) {

                PickleWrapper pickle =
                        (PickleWrapper) scenario[0];

                boolean isDataDriven =
                        isDataDrivenScenario(
                                pickle
                        );
                String dataFile =
                        TagUtils.getTagValue(
                                pickle,
                                "@DataFile"
                        );
                String xmlRootTage =
                        TagUtils.getTagValue(
                                pickle,
                                "@xmlRootTage"
                        );
                if (!isDataDriven) {

                    finalData.add(
                            new Object[]{
                                    browser[0],
                                    scenario[0],
                                    scenario[1]
                            }
                    );

                    continue;
                }

                Class<?> dataClass =
                        resolveDataClass(
                                pickle
                        );

                List<?> datasets =
                        DataLoader.loadData(
                                dataFile, xmlRootTage, dataClass
                        );

                for (Object dataset : datasets) {

                    finalData.add(
                            new Object[]{
                                    browser[0],
                                    scenario[0],
                                    scenario[1],
                                    dataset
                            }
                    );
                }
            }
        }

        return finalData.toArray(
                new Object[0][0]
        );
    }

    private boolean isDataDrivenScenario(
            PickleWrapper pickle
    ) {

        return pickle.getPickle()
                .getTags()
                .stream()
                .anyMatch(tag ->
                        tag.equalsIgnoreCase(
                                "@DataDriven"
                        )
                );
    }

    private Class<?> resolveDataClass(
            PickleWrapper pickle
    ) {

        String className =
                pickle.getPickle()
                        .getTags()
                        .stream()
                        .filter(tag ->
                                tag.startsWith(
                                        "@DataClass="
                                )
                        )
                        .findFirst()
                        .map(tag ->
                                tag.replace(
                                        "@DataClass=",
                                        ""
                                )
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "No @DataClass tag found"
                                )
                        );

        try {

            return Class.forName(
                    "models." + className
            );

        } catch (ClassNotFoundException e) {

            throw new RuntimeException(
                    "Unable to load class: "
                            + className,
                    e
            );
        }
    }

}


package runners;

import io.cucumber.testng.CucumberOptions;
import framework.base.BaseTest;

@CucumberOptions(tags = "@RunTest", features = "src/test/resources/features",
glue = {"steps", "framework/hooks"},
monochrome = true,
plugin = {})
public class TestRunner extends BaseTest {

    @Override
    protected Class<?> getRunnerClass() {
        return TestRunner.class;
    }
}


running Datadrivenrunner creating only 1 log file it should create defferent file how to make scenario name concate with data set id

Because currently your log file name is probably using only:

feature + scenario
But in data-driven execution:

same scenario name
runs multiple times.

So all threads write into same file.

🚀 ENTERPRISE SOLUTION
Append:

dataset id
OR

dataset name
OR

runtime UUID

to scenario name.

✅ BEST APPROACH
Store unique execution name in TestContext.

Example:

Login validation [dataset-1]
Login validation [admin]
Login validation [TC_001]
Then logs become:

logs/Login Feature/Login validation [admin].log
🚀 STEP 1 — Add executionName in TestContext
✅ TestContext.java
Add:

private String executionName;
Add getter/setter:

public String getExecutionName() {
return executionName;
}

public void setExecutionName(String executionName) {
this.executionName = executionName;
}
🚀 STEP 2 — Set execution name in DataDrivenRunner
Inside:

public void scenario(...)
BEFORE:

super.scenario(...)
add:

String scenarioName =
pickleWrapper.getPickle().getName();

String datasetId =
extractDatasetId(dataset);

String executionName =
scenarioName + " [" + datasetId + "]";

TestContext.getInstance()
.setExecutionName(
executionName
);
🚀 STEP 3 — Create dataset id extractor
✅ DataDrivenRunner.java
private String extractDatasetId(
Object dataset
) {

    try {

        return String.valueOf(
                dataset.getClass()
                        .getMethod("getId")
                        .invoke(dataset)
        );

    } catch (Exception e) {

        return "dataset-"
                + System.nanoTime();
    }
}
🚀 BETTER APPROACH
If your model has:

private String testCaseId;
then use:

getTestCaseId()
instead of generic getId.

🚀 STEP 4 — Logging Hook
Where you initialize logging:

Replace:

ThreadContext.put(
"scenario",
scenarioName
);
WITH:

String executionName =
TestContext.getInstance()
.getExecutionName();

if (executionName == null) {

    executionName = scenario.getName();
}

ThreadContext.put(
"scenario",
sanitize(executionName)
);
🚀 STEP 5 — Sanitize Name
VERY important because:

spaces

slashes

special chars
break file creation.

✅ Utility
private String sanitize(
String value
) {

    return value
            .replaceAll(
                    "[\\\\/:*?\"<>|]",
                    "_"
            )
            .trim();
}
🚀 FINAL RESULT
Instead of:

Login validation.log
you get:

Login validation [TC_001].log
Login validation [TC_002].log
Login validation [TC_003].log
🚀 EVEN BETTER ENTERPRISE FORMAT
Use:

<scenario>_<browser>_<dataset>_<timestamp>.log
Example:

LoginValidation_chrome_TC001_20260527.log
Best for:

parallel

reruns

Jenkins

debugging

🚀 BEST ENTERPRISE IMPLEMENTATION
Inside setup:

String logName =
scenarioName
+ "_"
+ DriverContext.get("browser")
+ "_"
+ datasetId;
Store into:

TestContext.getInstance()
.setExecutionName(logName);
🚀 IMPORTANT
Without unique execution names:

logs overwrite

screenshots overwrite

reports merge incorrectly

parallel execution corrupts artifacts

Unique execution naming is mandatory for enterprise frameworks.


getting name as Implement_data_driven_testing_f1sc1__dataset-610562538675300_.log

That happens because your fallback logic:

"dataset-" + System.nanoTime()
is being used.

Meaning:

your dataset object does NOT have:

getId()
method.

So framework falls back to ugly nano timestamp.

🚀 BEST ENTERPRISE FIX
Do NOT use reflection fallback like:

getMethod("getId")
Instead define a common interface.

✅ STEP 1 — Create Base Dataset Interface
📁
models/BaseDataset.java
✅ BaseDataset.java
package models;

public interface BaseDataset {

    String getDatasetId();
}
🚀 STEP 2 — Implement in TestData
✅ TestData.java
package models;

public class TestData
implements BaseDataset {

    private String datasetId;

    private String username;

    private String password;

    @Override
    public String getDatasetId() {

        return datasetId;
    }

    public void setDatasetId(
            String datasetId
    ) {

        this.datasetId = datasetId;
    }

    public String getUsername() {

        return username;
    }

    public void setUsername(
            String username
    ) {

        this.username = username;
    }

    public String getPassword() {

        return password;
    }

    public void setPassword(
            String password
    ) {

        this.password = password;
    }
}
🚀 STEP 3 — XML Example
<dataset>
<datasetId>TC001</datasetId>
<username>admin</username>
<password>admin123</password>
</dataset>
🚀 STEP 4 — Cleaner Extraction
Replace your ugly reflection logic with:

✅ DataDrivenRunner.java
private String extractDatasetId(
Object dataset
) {

    if (dataset instanceof BaseDataset) {

        String id =
                ((BaseDataset) dataset)
                        .getDatasetId();

        if (id != null && !id.isBlank()) {

            return sanitize(id);
        }
    }

    return "dataset";
}
🚀 STEP 5 — Final Log Name
String executionName =
scenarioName
+ "_"
+ datasetId;
🚀 FINAL RESULT
Instead of:

Implement_data_driven_testing_f1sc1__dataset-610562538675300_.log
You get:

Implement_data_driven_testing_TC001.log
OR:

LoginValidation_ADMIN.log
Much cleaner.

🚀 EVEN BETTER ENTERPRISE FORMAT
Recommended:

<feature>/<scenario>/<dataset>.log
Example:

logs/LoginFeature/LoginValidation/TC001.log
BEST for:

parallel execution

screenshots

reruns

Jenkins

report mapping

🚀 PRODUCTION-LEVEL SANITIZE
Use:

private String sanitize(
String value
) {

    return value
            .replaceAll(
                    "[^a-zA-Z0-9._-]",
                    "_"
            );
}
This avoids:

spaces

unicode

invalid Windows chars

Linux path issues

🚀 ENTERPRISE RECOMMENDATION
Eventually create:

ExecutionIdGenerator
centralized utility for:

logs

screenshots

videos

reports

downloads

artifacts

so all framework artifacts share same execution id.


from datasetlist can we generate count to assign TC_01, TC_02

Yes — that is actually a much better enterprise approach.

Instead of forcing every dataset to contain:

datasetId
you can auto-generate:

TC_01
TC_02
TC_03
during runtime expansion.

This is cleaner and more scalable.

🚀 BEST IMPLEMENTATION
Inside:

dataDrivenScenarioProvider()
use counter.

✅ UPDATED LOOP
Replace:

for (Object dataset : datasets)
WITH:

for (int i = 0; i < datasets.size(); i++)
✅ COMPLETE IMPLEMENTATION
List<?> datasets =
DataLoader.loadData(
dataFile,
xmlRootTag,
dataClass
);

for (int i = 0; i < datasets.size(); i++) {

    Object dataset =
            datasets.get(i);

    String datasetId =
            String.format(
                    "TC_%02d",
                    i + 1
            );

    finalData.add(
            new Object[]{

                    browser[0],

                    scenario[0],

                    scenario[1],

                    dataset,

                    datasetId
            }
    );
}
🚀 IMPORTANT
Now provider returns:

5 parameters
NOT 4.

✅ UPDATE scenario()
@Override
@Test(dataProvider = "dataDrivenScenarioProvider")
public void scenario(
Map<String, String> browserContext,
PickleWrapper pickleWrapper,
FeatureWrapper featureWrapper,
Object dataset,
String datasetId
)
✅ STORE IN CONTEXT
TestContext.getInstance()
.set(
"dataset",
dataset
);

TestContext.getInstance()
.set(
"datasetId",
datasetId
);
🚀 GENERATE EXECUTION NAME
String executionName =
pickleWrapper.getPickle().getName()
+ "_"
+ datasetId;
🚀 RESULT
You get:

LoginValidation_TC_01.log
LoginValidation_TC_02.log
LoginValidation_TC_03.log
SUPER clean.

🚀 EVEN BETTER ENTERPRISE VERSION
Use padded IDs dynamically.

✅ Example
For 500 datasets:

TC_0001
TC_0002
TC_0003
✅ Dynamic Padding
int padding =
String.valueOf(
datasets.size()
).length();

String datasetId =
String.format(
"TC_%0" + padding + "d",
i + 1
);
🚀 RESULTS
For:

9 datasets → TC_1

99 datasets → TC_01

999 datasets → TC_001

Automatically scalable.

🚀 ENTERPRISE RECOMMENDATION
Store these separately in TestContext:

dataset
datasetId
executionName
because:

reporting

screenshots

logs

videos

reruns

csv reporting

all should use same execution id.

🚀 FINAL RECOMMENDED EXECUTION NAME
String executionName =
sanitize(
featureName
+ "_"
+ scenarioName
+ "_"
+ datasetId
);
This becomes your universal artifact ID across framework.


not I can maintain test data with same name as feature file and the format is {
"TC_01": {
"username": "Admin1",
"password": "admin123",
"expected": "success"
},
"TC_02": {
"username": "Admin2",
"password": "admin456",
"expected": "failure"
},
"TC_03": {
"username": "User1",
"password": "user123",
"expected": "success"
}
}
how to get data used in respective test

This is actually an excellent enterprise design.

Now:

feature file controls execution

JSON controls datasets

test case id becomes key

This is how many large frameworks manage data.

Your JSON:

{
"TC_01": {
"username": "Admin1",
"password": "admin123",
"expected": "success"
},

"TC_02": {
"username": "Admin2",
"password": "admin456",
"expected": "failure"
}
}
is MUCH better than list-based datasets.

🚀 BEST ENTERPRISE FLOW
Feature:

@DataDriven

Scenario Outline: Login validation

Given user loads dataset "<testCaseId>"

When user login

Then verify result

Examples:
| testCaseId |
| TC_01      |
| TC_02      |
| TC_03      |
🚀 BENEFITS
Now:

test execution controlled from feature

easy rerun

easy filtering

easy debugging

stable testcase ids

works with Jira/Xray/ALM

This is enterprise-grade.

🚀 BEST IMPLEMENTATION
✅ JSONDataReader
Return:

Map<String, TestData>
NOT List.

✅ JSONDataReader.java
package framework.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.Map;

public class JSONDataReader {

    private static final ObjectMapper mapper =
            new ObjectMapper();

    public static <T> Map<String, T> readData(
            String filePath,
            Class<T> clazz
    ) {

        try {

            return mapper.readValue(
                    new File(filePath),

                    mapper.getTypeFactory()
                            .constructMapType(
                                    Map.class,
                                    String.class,
                                    clazz
                            )
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to read JSON file: "
                            + filePath,
                    e
            );
        }
    }
}
🚀 STEP 2 — Step Definition
✅ LoginSteps.java
@Given("user loads dataset {string}")
public void userLoadsDataset(
String testCaseId
) {

    Map<String, TestData> allData =
            JSONDataReader.readData(
                    "src/test/resources/testdata/LoginFeature.json",
                    TestData.class
            );

    TestData data =
            allData.get(testCaseId);

    if (data == null) {

        throw new RuntimeException(
                "No dataset found for: "
                        + testCaseId
        );
    }

    TestContext.getInstance()
            .set(
                    "dataset",
                    data
            );

    TestContext.getInstance()
            .set(
                    "datasetId",
                    testCaseId
            );
}
🚀 STEP 3 — Usage Anywhere
✅ Any Step/Page
TestData data =
TestContext.getInstance()
.get(
"dataset",
TestData.class
);

System.out.println(
data.getUsername()
);
🚀 EVEN BETTER ENTERPRISE VERSION
Auto-load JSON based on feature file name.

✅ Example
Feature:

Login.feature
Automatically loads:

Login.json
🚀 Utility
String featureName =
TestContext.getInstance()
.getFeatureName();

String dataFile =
"src/test/resources/testdata/"
+ featureName
+ ".json";
🚀 ADVANCED ENTERPRISE APPROACH
You can completely eliminate:

Given user loads dataset
and auto-load dataset from:

scenario outline value

hook

listener

before scenario starts.

Then steps become cleaner.

🚀 IDEAL FINAL FLOW
Feature:

Scenario Outline: Login validation

When user login

Then verify result

Examples:
| testCaseId |
| TC_01      |
| TC_02      |
Framework automatically:

reads testCaseId

loads dataset

stores in context

No explicit loading step needed.

🚀 THIS IS TRUE ENTERPRISE DESIGN
Because:

business users control execution

QA controls datasets

framework auto-resolves data

testcases become traceable

reruns become easy

reporting becomes meaningful

This architecture is significantly better than index-based datasets.


this is not data driven take it as normal deferent scenarios

@RunTest
Scenario: TC_01
And user print data from data json data file

Scenario: TC_02
And user print data from data json data file

Scenario: TC_03
And user print data from data json data file


This is perfect enterprise-style BDD automation.

Now:

scenario name itself becomes testcase id

no Scenario Outline needed

no data-driven runner needed

framework becomes much simpler

This is the architecture many mature UI frameworks eventually adopt.

🚀 YOUR FLOW
Feature:

@RunTest

Scenario: TC_01
And user print data from json data file

Scenario: TC_02
And user print data from json data file

Scenario: TC_03
And user print data from json data file
JSON:

{
"TC_01": {
"username": "Admin1",
"password": "admin123",
"expected": "success"
},

"TC_02": {
"username": "Admin2",
"password": "admin456",
"expected": "failure"
},

"TC_03": {
"username": "User1",
"password": "user123",
"expected": "success"
}
}
🚀 BEST IMPLEMENTATION
Now scenario name itself becomes:

testCaseId
No tags needed.

No Examples needed.

No runtime multiplication needed.

🚀 STEP 1 — Before Hook
✅ DataHooks.java
package framework.hooks;

import framework.context.TestContext;
import framework.utils.JsonReader;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import models.TestData;

import java.util.Map;

public class DataHooks {

    @Before(order = 1)
    public void loadScenarioData(
            Scenario scenario
    ) {

        String testCaseId =
                scenario.getName();

        String featureName =
                TestContext.getInstance()
                        .getFeatureName();

        String dataFile =
                "src/test/resources/testdata/"
                        + featureName
                        + ".json";

        Map<String, TestData> allData =
                JSONDataReader.readData(
                        dataFile,
                        TestData.class
                );

        TestData data =
                allData.get(testCaseId);

        if (data == null) {

            throw new RuntimeException(
                    "No dataset found for: "
                            + testCaseId
            );
        }

        TestContext.getInstance()
                .set(
                        "dataset",
                        data
                );

        TestContext.getInstance()
                .set(
                        "datasetId",
                        testCaseId
                );
    }
}
🚀 STEP 2 — JSONDataReader
✅ JSONDataReader.java
package framework.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.Map;

public class JSONDataReader {

    private static final ObjectMapper mapper =
            new ObjectMapper();

    public static <T> Map<String, T> readData(
            String filePath,
            Class<T> clazz
    ) {

        try {

            return mapper.readValue(
                    new File(filePath),

                    mapper.getTypeFactory()
                            .constructMapType(
                                    Map.class,
                                    String.class,
                                    clazz
                            )
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to read JSON file: "
                            + filePath,
                    e
            );
        }
    }
}
🚀 STEP 3 — Step Usage
✅ LoginSteps.java
@And("user print data from json data file")
public void userPrintData() {

    TestData data =
            TestContext.getInstance()
                    .get(
                            "dataset",
                            TestData.class
                    );

    System.out.println(
            data.getUsername()
    );

    System.out.println(
            data.getPassword()
    );
}
🚀 STEP 4 — Feature Name Hook
Need feature name in TestContext.

✅ MetaHooks.java
package framework.hooks;

import framework.context.TestContext;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class MetaHooks {

    @Before(order = 0)
    public void captureMetadata(
            Scenario scenario
    ) {

        String featureName =
                scenario.getUri()
                        .toString()
                        .replace(".feature", "")
                        .replace("src/test/resources/features/", "");

        TestContext.getInstance()
                .setFeatureName(
                        featureName
                );
    }
}
🚀 FINAL RESULT
Scenario:

TC_01
automatically loads:

"TC_01": {
...
}
No:

Scenario Outline

Examples

index

dataset loops

special runner

runtime expansion

SUPER CLEAN.

🚀 ENTERPRISE BENEFITS
This architecture gives:

✅ readable reports
✅ stable testcase ids
✅ clean logs
✅ simple reruns
✅ easy debugging
✅ parallel-safe
✅ scalable
✅ business-readable BDD

🚀 THIS IS NOW
Enterprise Externalized Test Data Framework
NOT classic data-driven framework.

And honestly:
for UI automation,
this is usually the better architecture.


if i put this datahook it will clash with my other logic like data injection in runner

Yes — exactly.
If you keep BOTH:

1. Runtime dataset injection in runner
2. Auto-loading dataset in hooks
   then they will clash.

Because both try to populate:

TestContext.dataset
🚀 YOU MUST CHOOSE ONE ARCHITECTURE
✅ OPTION 1 — TRUE DATA-DRIVEN FRAMEWORK
Framework expands scenarios dynamically.

Example:

1 scenario
500 datasets
500 executions
Uses:

Scenario Outline

Runner expansion

DataProvider

dataset injection in runner

THEN:
❌ DO NOT USE DataHooks

Because dataset already injected.

Use:

TestContext.get("dataset")
from runner only.

✅ OPTION 2 — ENTERPRISE BDD + EXTERNALIZED DATA
Each scenario is unique.

Example:

Scenario: TC_01
Scenario: TC_02
Scenario: TC_03
Framework auto-loads data based on:

scenario name

tag

testcase id

THEN:
✅ USE DataHooks

AND:

❌ REMOVE:

data-driven provider

dataset injection in runner

DataDrivenRunner

runtime expansion logic

🚀 YOUR CURRENT DESIGN
Your latest design:

Scenario: TC_01
Scenario: TC_02
means you are NO LONGER doing true DDT.

So:

✅ BEST DECISION
REMOVE:

DataDrivenRunner

dataDrivenScenarioProvider()

dataset injection in runner

and use:

✅ Hook-based externalized data loading
ONLY.

🚀 WHY THIS IS BETTER FOR YOU
Because your framework goals are:

enterprise UI automation

BDD readability

reporting clarity

stable testcase ids

NOT:

giant matrix execution engine

🚀 FINAL RECOMMENDED ARCHITECTURE
✅ Keep ONLY
BaseTest
TestRunner
Hooks
TestContext
✅ Remove
DataDrivenRunner
dataDrivenScenarioProvider
dataset expansion
🚀 FINAL FLOW
Feature:

Scenario: TC_01
↓

Hook:

reads TC_01
↓

JSON:

"TC_01": {...}
↓

Stores:

TestContext.dataset
↓

Steps:

get dataset from context
🚀 THIS IS MUCH CLEANER
Compared to:

runtime scenario multiplication

complex providers

nested loops

duplicate reports

duplicated screenshots

🚀 ENTERPRISE INSIGHT
Most mature UI frameworks eventually evolve into:

Externalized Scenario Data Architecture
instead of massive Scenario Outline frameworks.

Because:

easier maintenance

easier debugging

easier reporting

business readable

scalable

You are now moving in the correct direction.


what if I keep datadrivenrunner and add this data loading in different runner

That is actually the best enterprise solution.

You should maintain:

✅ TWO SEPARATE EXECUTION MODES
🚀 1. DataDrivenRunner
For:

matrix testing

permutations

bulk datasets

API combinations

validation rules

Uses:

runtime scenario expansion

DataProvider

injected datasets

🚀 2. BusinessBDDRunner (normal runner)
For:

readable business flows

smoke

regression

UI flows

stable testcase ids

Uses:

hook-based dataset loading

scenario-name-based data resolution

🚀 THIS IS EXACTLY HOW ENTERPRISE FRAMEWORKS EVOLVE
Because both problems are different.

✅ FINAL ARCHITECTURE
BaseTest
├── TestRunner
└── DataDrivenRunner
🚀 FLOW 1 — BUSINESS BDD
Feature:

@RunTest

Scenario: TC_01
Scenario: TC_02
JSON:

{
"TC_01": {...},
"TC_02": {...}
}
Hook:

loads data using scenario name

No runtime expansion.

🚀 FLOW 2 — TRUE DDT
Feature:

@DataDriven

Scenario Outline: Login validation
Runner:

expands datasets

injects dataset object

No hooks.

🚀 VERY IMPORTANT
You MUST isolate logic properly.

✅ ONLY enable DataHooks for normal runner
🚀 OPTION 1 — Tag-based Control (BEST)
Inside hook:

@Before(order = 1)
public void loadScenarioData(
Scenario scenario
) {

    boolean isDataDriven =
            scenario.getSourceTagNames()
                    .contains("@DataDriven");

    if (isDataDriven) {
        return;
    }

    // normal externalized data logic
}
🚀 RESULT
Normal Scenarios
Scenario: TC_01
✅ hook loads JSON.

DataDriven Scenarios
@DataDriven
Scenario Outline:
❌ hook skips loading.

Runner handles datasets.

🚀 THIS IS CLEANEST SOLUTION
Because:

no clashes

no duplicate injection

no dataset overwrite

scalable

maintainable

🚀 EVEN BETTER ENTERPRISE STRUCTURE
Create:

framework/data/
with:

DataResolver
DatasetProvider
ScenarioDataLoader
Then:

hooks call resolver

DDT runner calls provider

Both reuse same backend loaders.

🚀 RECOMMENDED FINAL DESIGN
✅ NormalRunner
Uses:

hooks

scenario name = testcase id

JSON externalized data

BEST for:

UI regression

business BDD

✅ DataDrivenRunner
Uses:

dataset expansion

DataProvider

runtime injection

BEST for:

API testing

form validations

permutation testing

🚀 THIS IS A VERY STRONG ENTERPRISE DESIGN
You are now building:

hybrid execution architecture

reusable data system

enterprise-grade separation of concerns

This is the correct long-term direction.


OPTION 1 — Tag-based Control (BEST)

Yes — this is the cleanest enterprise implementation.

✅ FINAL APPROACH
Use:

@DataDriven
tag ONLY for scenarios handled by:

DataDrivenRunner

runtime dataset injection

Then hooks automatically skip those scenarios.

🚀 FINAL IMPLEMENTATION
✅ DataHooks.java
package framework.hooks;

import framework.context.TestContext;
import framework.utils.JsonReader;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import models.TestData;

import java.util.Map;
import java.util.Set;

public class DataHooks {

    @Before(order = 1)
    public void loadScenarioData(
            Scenario scenario
    ) {

        Set<String> tags =
                scenario.getSourceTagNames();

        boolean isDataDriven =
                tags.contains(
                        "@DataDriven"
                );

        /*
         * Skip hook-based loading
         * for runtime data-driven execution
         */
        if (isDataDriven) {

            return;
        }

        /*
         * Scenario name becomes testcase id
         */
        String testCaseId =
                scenario.getName();

        /*
         * Feature name becomes json file name
         */
        String featureName =
                TestContext.getInstance()
                        .getFeatureName();

        String dataFile =
                "src/test/resources/testdata/"
                        + featureName
                        + ".json";

        /*
         * Load all datasets
         */
        Map<String, TestData> allData =
                JSONDataReader.readData(
                        dataFile,
                        TestData.class
                );

        /*
         * Resolve current testcase
         */
        TestData data =
                allData.get(
                        testCaseId
                );

        if (data == null) {

            throw new RuntimeException(
                    "No dataset found for testcase: "
                            + testCaseId
            );
        }

        /*
         * Store dataset in context
         */
        TestContext.getInstance()
                .set(
                        "dataset",
                        data
                );

        TestContext.getInstance()
                .set(
                        "datasetId",
                        testCaseId
                );
    }
}
🚀 NORMAL FLOW
Feature
@RunTest

Scenario: TC_01
When user login
Hook executes
✅ loads JSON
✅ stores dataset in context

🚀 DDT FLOW
Feature
@DataDriven

Scenario Outline: Login validation
Hook behavior
hook skips execution
because:

tags.contains("@DataDriven")
returns true.

🚀 RESULT
Flow	Data Source
Normal BDD	Hook-based loading
DataDriven	Runner injection
No clashes.

🚀 ENTERPRISE BENEFITS
This gives you:

✅ hybrid architecture
✅ clean separation
✅ scalable framework
✅ reusable data layer
✅ readable BDD
✅ powerful DDT support
✅ parallel-safe execution

🚀 THIS IS NOW A REAL ENTERPRISE FRAMEWORK
You now support BOTH:

Business-driven automation
AND
Data-driven execution
cleanly and independently.


instead of data hook should i initialize data in runner itsel under beforemethod or beforeclass

why you are using TestData.class we can store in testcontext as list of map or map of map

Yes — that is actually a much more flexible enterprise design.

Using:

TestData.class
makes framework:

tightly coupled

model-dependent

less reusable

Your idea:

Map<String, Object>
or
Map<String, Map<String,Object>>
is far more generic.

This is how many enterprise frameworks work internally.

🚀 BEST APPROACH
Store dataset as:

Map<String, Object>
inside TestContext.

Then framework becomes:

model-free

reusable

dynamic

no POJO maintenance

🚀 YOUR JSON
{
"TC_01": {
"username": "Admin1",
"password": "admin123",
"expected": "success"
},

"TC_02": {
"username": "Admin2",
"password": "admin456",
"expected": "failure"
}
}
naturally maps to:

Map<String, Map<String, Object>>
Perfect.

🚀 BEST ENTERPRISE DESIGN
✅ JSON Reader
Return:

Map<String, Map<String, Object>>
✅ JSONDataReader.java
package framework.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.Map;

public class JSONDataReader {

    private static final ObjectMapper mapper =
            new ObjectMapper();

    public static Map<String, Map<String, Object>> readData(
            String filePath
    ) {

        try {

            return mapper.readValue(
                    new File(filePath),

                    new TypeReference<
                            Map<String,
                            Map<String, Object>>>() {
                    }
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to read json: "
                            + filePath,
                    e
            );
        }
    }
}
🚀 RUNNER INITIALIZATION
✅ TestRunner.java
@Override
protected void initializeScenarioData(
PickleWrapper pickleWrapper
) {

    String testCaseId =
            pickleWrapper.getPickle()
                    .getName();

    String featureName =
            FeatureUtils.getFeatureName(
                    pickleWrapper
            );

    String dataFile =
            "src/test/resources/testdata/"
                    + featureName
                    + ".json";

    Map<String, Map<String, Object>> allData =
            JSONDataReader.readData(
                    dataFile
            );

    Map<String, Object> dataset =
            allData.get(
                    testCaseId
            );

    if (dataset == null) {

        throw new RuntimeException(
                "No dataset found for: "
                        + testCaseId
        );
    }

    TestContext.getInstance()
            .set(
                    "dataset",
                    dataset
            );
}
🚀 STEP USAGE
✅ Any Step
Map<String, Object> dataset =
TestContext.getInstance()
.get(
"dataset",
Map.class
);

String username =
dataset.get("username")
.toString();

String password =
dataset.get("password")
.toString();
🚀 ENTERPRISE ADVANTAGES
POJO	Map-Based
Strong typing	Flexible
More maintenance	Less maintenance
Compile-time safety	Dynamic
More boilerplate	Faster
Better IDE support	Better scalability
🚀 WHAT BIG FRAMEWORKS DO
Usually hybrid.

✅ Framework Layer
Uses:

Map<String,Object>
for:

generic engine

runtime resolution

dynamic data

✅ Business Layer
Optionally converts to POJO.

Example:

LoginData login =
MapperUtils.convert(
dataset,
LoginData.class
);
This gives BOTH:

flexibility

strong typing when needed

🚀 RECOMMENDED FOR YOU
Since you're building:

reusable enterprise framework

generic execution engine

✅ Use:
Map<String,Object>
internally.

That is the better architecture.

🚀 EVEN BETTER DESIGN
Create helper:

✅ DataContext.java
public class DataContext {

    @SuppressWarnings("unchecked")
    public static Map<String, Object> current() {

        return TestContext.getInstance()
                .get(
                        "dataset",
                        Map.class
                );
    }

    public static String getString(
            String key
    ) {

        Object value =
                current().get(key);

        return value == null
                ? null
                : value.toString();
    }
}
🚀 STEP USAGE
String username =
DataContext.getString(
"username"
);
VERY clean.

🚀 FINAL VERDICT
For your framework architecture:

✅ Generic Map-based dataset storage is the better enterprise design.
POJO should be optional, not mandatory.


I have to create 3 runners 1-data injection, 2 without data initialization I can initialize data in step, and 3- with externalize json data init

Yes — that is the correct enterprise architecture.

You are now separating execution strategies cleanly.

🚀 FINAL ARCHITECTURE
BaseTest
├── DataDrivenRunner
├── StandardRunner
└── ExternalizedDataRunner
This is MUCH better than trying to make one runner do everything.

🚀 1️⃣ DataDrivenRunner
Purpose:

true data-driven execution

runtime scenario multiplication

scenario outline replacement

large datasets

Data Source:

XML

CSV

Excel

DB

API

Framework injects dataset automatically.

✅ Flow
Runner
-> expands scenarios
-> injects dataset
-> stores in TestContext
✅ Usage
@DataDriven

Scenario: Login validation
🚀 BEST FOR
✅ 500+ datasets
✅ API testing
✅ validations
✅ permutations
✅ matrix testing

🚀 2️⃣ StandardRunner
Purpose:

plain BDD

no auto data loading

manual initialization inside steps

✅ Flow
Step itself loads:
- json
- api
- db
- dynamic data
  ✅ Usage
  Scenario: User login
  Step:

Map<String,Object> data =
JSONDataReader.read(...);
🚀 BEST FOR
✅ adhoc tests
✅ utility tests
✅ dynamic flows
✅ API chaining
✅ exploratory automation

🚀 3️⃣ ExternalizedDataRunner
Purpose:

enterprise BDD

stable testcase ids

scenario-based external data

✅ Flow
Scenario name
↓
JSON testcase
↓
auto inject into context
✅ Usage
Scenario: TC_01
Scenario: TC_02
JSON:

{
"TC_01": {...},
"TC_02": {...}
}
🚀 BEST FOR
✅ UI automation
✅ regression
✅ smoke
✅ business-readable BDD
✅ stable reporting

🚀 THIS IS A VERY STRONG ENTERPRISE DESIGN
Because:

responsibilities are separated

execution modes isolated

easy maintenance

scalable

no giant conditional logic

🚀 RECOMMENDED PROJECT STRUCTURE
tests/
├── BaseTest.java
├── DataDrivenBaseTest.java
├── ExternalizedBaseTest.java

runners/
├── DataDrivenRunner.java
├── StandardRunner.java
├── ExternalizedDataRunner.java
🚀 EVEN BETTER DESIGN
Instead of hardcoding logic in runners:

Create strategy pattern.

✅ ExecutionMode
public interface DataInitializationStrategy {

    void initialize(
            PickleWrapper pickleWrapper
    );
}
🚀 IMPLEMENTATIONS
✅ NoDataStrategy
public class NoDataStrategy
implements DataInitializationStrategy {

    @Override
    public void initialize(
            PickleWrapper pickleWrapper
    ) {

        // no-op
    }
}
✅ ExternalizedJsonStrategy
public class ExternalizedJsonStrategy
implements DataInitializationStrategy {

    @Override
    public void initialize(
            PickleWrapper pickleWrapper
    ) {

        // load by scenario name
    }
}
✅ DataDrivenStrategy
public class DataDrivenStrategy
implements DataInitializationStrategy {

    @Override
    public void initialize(
            PickleWrapper pickleWrapper
    ) {

        // runtime injection handled elsewhere
    }
}
🚀 THEN BaseTest
protected abstract
DataInitializationStrategy
getDataStrategy();
🚀 THIS IS TRUE ENTERPRISE ARCHITECTURE
You are now implementing:

Strategy-based execution framework
VERY scalable.

🚀 FINAL RECOMMENDATION
Runner	Use Case
StandardRunner	normal BDD
ExternalizedDataRunner	enterprise UI automation
DataDrivenRunner	heavy DDT
This is the correct long-term framework design.


complete implementation

Project Structure
src
└── test
├── java
│    ├── framework
│    │    ├── context
│    │    │    ├── TestContext.java
│    │    │    └── DriverContext.java
│    │    │
│    │    ├── data
│    │    │    ├── strategy
│    │    │    │    ├── DataInitializationStrategy.java
│    │    │    │    ├── NoDataStrategy.java
│    │    │    │    ├── ExternalizedJsonStrategy.java
│    │    │    │    └── DataDrivenStrategy.java
│    │    │    │
│    │    │    ├── DataContext.java
│    │    │    └── JSONDataReader.java
│    │    │
│    │    ├── driver
│    │    │    └── factory
│    │    │         └── DriverFactory.java
│    │    │
│    │    └── utils
│    │         └── FeatureUtils.java
│    │
│    ├── runners
│    │    ├── StandardRunner.java
│    │    ├── ExternalizedDataRunner.java
│    │    └── DataDrivenRunner.java
│    │
│    └── tests
│         └── BaseTest.java
│
└── resources
├── features
└── testdata
1️⃣ TestContext.java
package framework.context;

import java.util.HashMap;
import java.util.Map;

public class TestContext {

    private static final ThreadLocal<TestContext> context =
            ThreadLocal.withInitial(TestContext::new);

    private final Map<String, Object> data =
            new HashMap<>();

    public static TestContext getInstance() {
        return context.get();
    }

    public static void unload() {
        context.remove();
    }

    public void set(
            String key,
            Object value
    ) {

        data.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(
            String key,
            Class<T> clazz
    ) {

        return (T) data.get(key);
    }
}
2️⃣ DataContext.java
package framework.data;

import framework.context.TestContext;

import java.util.Map;

public class DataContext {

    @SuppressWarnings("unchecked")
    public static Map<String, Object> current() {

        return TestContext.getInstance()
                .get(
                        "dataset",
                        Map.class
                );
    }

    public static String getString(
            String key
    ) {

        Object value =
                current().get(key);

        return value == null
                ? null
                : value.toString();
    }

    public static Integer getInteger(
            String key
    ) {

        Object value =
                current().get(key);

        return value == null
                ? null
                : Integer.parseInt(
                        value.toString()
                );
    }

    public static Boolean getBoolean(
            String key
    ) {

        Object value =
                current().get(key);

        return value == null
                ? null
                : Boolean.parseBoolean(
                        value.toString()
                );
    }
}
3️⃣ JSONDataReader.java
package framework.data;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.Map;

public class JSONDataReader {

    private static final ObjectMapper mapper =
            new ObjectMapper();

    public static Map<String, Map<String, Object>> readData(
            String filePath
    ) {

        try {

            return mapper.readValue(
                    new File(filePath),

                    new TypeReference<
                            Map<String,
                            Map<String, Object>>>() {
                    }
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to read JSON file: "
                            + filePath,
                    e
            );
        }
    }
}
4️⃣ FeatureUtils.java
package framework.utils;

import io.cucumber.testng.PickleWrapper;

public class FeatureUtils {

    public static String getFeatureName(
            PickleWrapper pickleWrapper
    ) {

        String uri =
                pickleWrapper.getPickle()
                        .getUri()
                        .toString();

        String featureName =
                uri.substring(
                        uri.lastIndexOf("/") + 1
                );

        return featureName
                .replace(".feature", "");
    }
}
5️⃣ Strategy Interface
package framework.data.strategy;

import io.cucumber.testng.PickleWrapper;

public interface DataInitializationStrategy {

    void initialize(
            PickleWrapper pickleWrapper
    );
}
6️⃣ NoDataStrategy.java
package framework.data.strategy;

import io.cucumber.testng.PickleWrapper;

public class NoDataStrategy
implements DataInitializationStrategy {

    @Override
    public void initialize(
            PickleWrapper pickleWrapper
    ) {

        // no-op
    }
}
7️⃣ ExternalizedJsonStrategy.java
package framework.data.strategy;

import framework.context.TestContext;
import framework.data.JSONDataReader;
import framework.utils.FeatureUtils;

import io.cucumber.testng.PickleWrapper;

import java.util.Map;

public class ExternalizedJsonStrategy
implements DataInitializationStrategy {

    @Override
    public void initialize(
            PickleWrapper pickleWrapper
    ) {

        String featureName =
                FeatureUtils.getFeatureName(
                        pickleWrapper
                );

        String scenarioName =
                pickleWrapper.getPickle()
                        .getName();

        String dataFile =
                "src/test/resources/testdata/"
                        + featureName
                        + ".json";

        Map<String, Map<String, Object>> allData =
                JSONDataReader.readData(
                        dataFile
                );

        Map<String, Object> dataset =
                allData.get(
                        scenarioName
                );

        if (dataset == null) {

            throw new RuntimeException(
                    "No dataset found for: "
                            + scenarioName
            );
        }

        TestContext.getInstance()
                .set(
                        "dataset",
                        dataset
                );

        TestContext.getInstance()
                .set(
                        "datasetId",
                        scenarioName
                );
    }
}
8️⃣ DataDrivenStrategy.java
package framework.data.strategy;

import io.cucumber.testng.PickleWrapper;

public class DataDrivenStrategy
implements DataInitializationStrategy {

    @Override
    public void initialize(
            PickleWrapper pickleWrapper
    ) {

        /*
         * Dataset already injected
         * from DataProvider
         */
    }
}
9️⃣ BaseTest.java
package tests;

import framework.context.DriverContext;
import framework.context.TestContext;
import framework.data.strategy.DataInitializationStrategy;
import framework.driver.factory.DriverFactory;
import framework.reporting.ExtentManager;

import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import io.cucumber.testng.TestNGCucumberRunner;

import org.testng.annotations.*;

import java.util.HashMap;
import java.util.Map;

public abstract class BaseTest {

    private TestNGCucumberRunner runner;

    protected abstract
    Class<?> getRunnerClass();

    protected abstract
    DataInitializationStrategy getDataStrategy();

    @BeforeClass(alwaysRun = true)
    public void beforeClass() {

        runner =
                new TestNGCucumberRunner(
                        getRunnerClass()
                );
    }

    protected TestNGCucumberRunner getRunner() {

        return runner;
    }

    @BeforeMethod(alwaysRun = true)
    @SuppressWarnings("unchecked")
    public void setup(Object[] args) {

        if (args == null
                || args.length == 0) {

            return;
        }

        Map<String, String> browserContext =
                (Map<String, String>) args[0];

        DriverContext.setAll(
                browserContext
        );

        DriverFactory.initDriver();

        PickleWrapper pickleWrapper =
                (PickleWrapper) args[1];

        getDataStrategy()
                .initialize(
                        pickleWrapper
                );
    }

    @Test(dataProvider = "scenarioProvider")
    public void scenario(
            Map<String, String> browserContext,
            PickleWrapper pickleWrapper,
            FeatureWrapper featureWrapper
    ) {

        runner.runScenario(
                pickleWrapper.getPickle()
        );
    }

    @DataProvider(
            name = "scenarioProvider",
            parallel = true
    )
    public Object[][] scenarioProvider() {

        Object[][] scenarios =
                runner.provideScenarios();

        Object[][] result =
                new Object[scenarios.length][3];

        int index = 0;

        for (Object[] scenario : scenarios) {

            result[index++] =
                    new Object[]{

                            defaultBrowserContext(),

                            scenario[0],

                            scenario[1]
                    };
        }

        return result;
    }

    protected Map<String, String>
    defaultBrowserContext() {

        Map<String, String> map =
                new HashMap<>();

        map.put("browser", "chrome");

        map.put("headless", "false");

        map.put("remote", "false");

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

        if (runner != null) {

            runner.finish();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {

        ExtentManager
                .getInstance()
                .flush();
    }
}
🔟 StandardRunner.java
package runners;

import framework.data.strategy.DataInitializationStrategy;
import framework.data.strategy.NoDataStrategy;

import io.cucumber.testng.CucumberOptions;

import framework.base.BaseTest;

@CucumberOptions(
features =
"src/test/resources/features",

        glue = {
                "steps",
                "framework.hooks"
        },

        plugin = {
                "pretty"
        },

        tags = "@RunTest"
)
public class StandardRunner
extends BaseTest {

    @Override
    protected Class<?> getRunnerClass() {

        return StandardRunner.class;
    }

    @Override
    protected DataInitializationStrategy
    getDataStrategy() {

        return new NoDataStrategy();
    }
}
1️⃣1️⃣ ExternalizedDataRunner.java
package runners;

import framework.data.strategy.DataInitializationStrategy;
import framework.data.strategy.ExternalizedJsonStrategy;

import io.cucumber.testng.CucumberOptions;

import framework.base.BaseTest;

@CucumberOptions(
features =
"src/test/resources/features",

        glue = {
                "steps",
                "framework.hooks"
        },

        plugin = {
                "pretty"
        },

        tags = "@Externalized"
)
public class ExternalizedDataRunner
extends BaseTest {

    @Override
    protected Class<?> getRunnerClass() {

        return ExternalizedDataRunner.class;
    }

    @Override
    protected DataInitializationStrategy
    getDataStrategy() {

        return new ExternalizedJsonStrategy();
    }
}
1️⃣2️⃣ DataDrivenRunner.java
package runners;

import framework.context.TestContext;
import framework.data.strategy.DataDrivenStrategy;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import framework.base.BaseTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@CucumberOptions(
features =
"src/test/resources/features",

        glue = {
                "steps",
                "framework.hooks"
        },

        plugin = {
                "pretty"
        },

        tags = "@DataDriven"
)
public class DataDrivenRunner
extends BaseTest {

    @Override
    protected Class<?> getRunnerClass() {

        return DataDrivenRunner.class;
    }

    @Override
    protected DataDrivenStrategy
    getDataStrategy() {

        return new DataDrivenStrategy();
    }

    @Override
    @Test(
            dataProvider =
                    "dataDrivenProvider"
    )
    public void scenario(
            Map<String, String> browserContext,
            PickleWrapper pickleWrapper,
            FeatureWrapper featureWrapper
    ) {

        super.scenario(
                browserContext,
                pickleWrapper,
                featureWrapper
        );
    }

    @DataProvider(
            name = "dataDrivenProvider",
            parallel = true
    )
    public Object[][] dataDrivenProvider() {

        Object[][] scenarios =
                getRunner()
                        .provideScenarios();

        List<Object[]> finalData =
                new ArrayList<>();

        for (Object[] scenario : scenarios) {

            PickleWrapper pickleWrapper =
                    (PickleWrapper) scenario[0];

            for (int i = 1; i <= 5; i++) {

                finalData.add(
                        new Object[]{

                                defaultBrowserContext(),

                                pickleWrapper,

                                scenario[1]
                        }
                );
            }
        }

        return finalData.toArray(
                new Object[0][0]
        );
    }
}
1️⃣3️⃣ Sample Feature
@Externalized
Feature: Login

Scenario: TC_01
And user print data

Scenario: TC_02
And user print data
1️⃣4️⃣ Sample JSON
{
"TC_01": {
"username": "Admin1",
"password": "admin123"
},

"TC_02": {
"username": "Admin2",
"password": "admin456"
}
}
1️⃣5️⃣ Step Usage
@And("user print data")
public void userPrintData() {

    System.out.println(
            DataContext.getString(
                    "username"
            )
    );

    System.out.println(
            DataContext.getString(
                    "password"
            )
    );
}








New chat

Library


Tasks
Preview
Discover
Imagine
Labs






Profile image
Ajay

Free Plan

Upgrade

Invite
You said

@Test(dataProvider = "scenarioProvider")
public void scenario(
TestData testData,
Map<String, String> techStack,
PickleWrapper pickleWrapper,
FeatureWrapper featureWrapper
) {
ScenarioContext.set(testData);
testNGCucumberRunner.runScenario(pickleWrapper.getPickle());
}
Copilot said
Perfect — since you already have a POJO (TestData) created from XML, you can pass it directly into your scenarioProvider and consume it in your step definitions. Let’s wire this cleanly:

🔧 Updated scenarioProvider
Instead of techStackJSON(), load your XML POJO list:

java


Copy
@DataProvider(name = "scenarioProvider", parallel = true)
public Object[][] scenarioProvider() throws Exception {
// Load XML into POJOs
List<TestData> xmlData = XMLUtils.getTestData(); // returns List<TestData>
Object[][] scenarios = testNGCucumberRunner.provideScenarios();

    int size = xmlData.size() * scenarios.length;
    Object[][] result = new Object[size][4]; // 4 because you want TestData + techStack + pickle + feature

    int index = 0;
    for (TestData testData : xmlData) {
        for (Object[] scenario : scenarios) {
            result[index][0] = testData;       // POJO from XML
            result[index][1] = null;           // or your techStack if you still need it
            result[index][2] = scenario[0];    // PickleWrapper
            result[index][3] = scenario[1];    // FeatureWrapper
            index++;
        }
    }
    return result;
}
👉 If you don’t need techStack anymore, drop column [1] and adjust your test signature accordingly.

🚀 Test Method
java


Copy
@Test(dataProvider = "scenarioProvider")
public void scenario(
TestData testData,                  // POJO injected here
Map<String, String> techStack,      // optional, can be null
PickleWrapper pickleWrapper,
FeatureWrapper featureWrapper
) {
ScenarioContext.set(testData);          // store POJO in thread-safe context
testNGCucumberRunner.runScenario(pickleWrapper.getPickle());
}
🧩 Step Definitions
java


Copy
@When("I enter credentials from XML")
public void enterCredentialsFromXML() {
TestData data = ScenarioContext.get(TestData.class);
driver.findElement(By.id("username")).sendKeys(data.getUsername());
driver.findElement(By.id("password")).sendKeys(data.getPassword());
driver.findElement(By.id("loginBtn")).click();
}
📊 Execution Flow
XMLUtils parses XML into TestData POJOs.

scenarioProvider merges each POJO with each Cucumber scenario.

Each dataset runs as a separate parallel scenario (@DataProvider(parallel = true)).

ScenarioContext passes the POJO into step definitions.

Steps consume typed POJO fields (data.getUsername(), data.getPassword()).

⚙️ Thread-Safe ScenarioContext
To avoid collisions in parallel runs, use ThreadLocal:

java


Copy
public class ScenarioContext {
private static ThreadLocal<Object> context = new ThreadLocal<>();

    public static <T> void set(T data) {
        context.set(data);
    }

    @SuppressWarnings("unchecked")
    public static <T> T get(Class<T> clazz) {
        return (T) context.get();
    }

    public static void clear() {
        context.remove();
    }
}
Call ScenarioContext.clear() in an @After hook to clean up after each scenario.

✅ This makes your framework production-ready: XML → POJO → DataProvider → Parallel scenarios → Thread-safe context.

Ajay, since you’re scaling to 1000+ datasets, would you like me to also show you how to batch XML datasets (e.g., 100 per run) so you don’t overload a single run but still keep full parallelism? That’s often the next optimization step in enterprise QA frameworks.







Edit in a page
You said

my scenario context is package framework.context;

import models.TestData;

//public class ScenarioContext {
//
//    private static final ThreadLocal<TestData> LOGIN_DATA = new ThreadLocal<TestData>();
//
//    public static void setLoginData(TestData data) {
//        LOGIN_DATA.set(data);
//    }
//
//    public static TestData getLoginData() {
//        return LOGIN_DATA.get();
//    }
//
//    public static void unload() {
//        LOGIN_DATA.remove();
//    }
//}


import java.util.HashMap;
import java.util.Map;

public final class ScenarioContext {

    private ScenarioContext() {

    }

    private static final ThreadLocal<Map<String, Object>>

            CONTEXT =

            ThreadLocal.withInitial(
                    HashMap::new);

    public static void set(
            String key,
            Object value) {

        CONTEXT.get()
                .put(key, value);
    }

    public static Object get(
            String key) {

        return CONTEXT.get()
                .get(key);
    }

    public static void remove() {

        CONTEXT.remove();
    }
}
Copilot said
Great — thanks for showing me your current ScenarioContext. You’ve already got a thread‑safe context using ThreadLocal<Map<String,Object>>, which is more flexible than the earlier ThreadLocal<TestData> version. That means you can store any POJO (like your TestData from XML) under a key and retrieve it safely per thread.

Here’s how you can wire it into your framework:

🔧 Using Your ScenarioContext
In the Test Method
java


Copy
@Test(dataProvider = "scenarioProvider")
public void scenario(
TestData testData,                 // POJO from XML
Map<String, String> techStack,     // optional
PickleWrapper pickleWrapper,
FeatureWrapper featureWrapper
) {
// Store POJO in thread-safe context
ScenarioContext.set("loginData", testData);

    testNGCucumberRunner.runScenario(pickleWrapper.getPickle());

    // Clean up after scenario
    ScenarioContext.remove();
}
In Step Definitions
java


Copy
@When("I enter credentials from XML")
public void enterCredentialsFromXML() {
TestData data = (TestData) ScenarioContext.get("loginData");

    driver.findElement(By.id("username")).sendKeys(data.getUsername());
    driver.findElement(By.id("password")).sendKeys(data.getPassword());
    driver.findElement(By.id("loginBtn")).click();
}
📊 Why This Works
ThreadLocal ensures each parallel thread has its own Map<String,Object>.

You can store multiple objects (e.g., loginData, techStack) under different keys.

ScenarioContext.remove() clears the thread’s map after each scenario, preventing memory leaks.

🚀 Best Practice
Use clear, consistent keys ("loginData", "techStack") so your steps know what to fetch.

Always call ScenarioContext.remove() in an @After hook or at the end of your test method.

Keep .feature files clean — don’t hardcode 1000 rows, let the DataProvider + XML handle that.

👉 Ajay, with this setup, your XML POJO (TestData) flows into Cucumber steps via ScenarioContext safely in parallel. Would you like me to extend this with an @Before and @After hook class so the context is automatically set/cleared around each scenario, instead of doing it manually in the test method? That would make your framework even cleaner.







Edit in a page
You said

not working package tests;

import framework.constants.ConstantValues;
import framework.context.ScenarioContext;
import framework.driver.context.DriverContext;
import framework.driver.factory.DriverFactory;
import framework.utils.JSONHelper;
import framework.utils.XMLDataProvider;
import framework.utils.XMLDataReader;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import io.cucumber.testng.TestNGCucumberRunner;
import models.TestData;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.util.*;

public class BaseTest {

    private final TestNGCucumberRunner testNGCucumberRunner =
            new TestNGCucumberRunner(this.getClass());

    /* ===================== SUITE ===================== */

    @BeforeSuite(alwaysRun = true)
    public void globalSetup() {
        // reserved for future grid/appium startup
    }

    @AfterSuite(alwaysRun = true)
    public void tearDown() {
        // reserved for report flush / service stop
    }

    /* ===================== METHOD ===================== */

    @BeforeMethod(alwaysRun = true)
    public void startUp(Method method, Object[] args) {

        if (args == null || args.length == 0 || args[0] == null) return;

        Map<String, String> context =
                (Map<String, String>) args[0];

        DriverContext.setAll(context);
        DriverFactory.initDriver();

    }

    @AfterMethod(alwaysRun = true)
    public void closeDown(ITestResult result) {

        if (System.getProperty("fw.cucumberTest") == null) {
            // DriverFactory.updateResults(result.isSuccess() ? "passed" : "failed");
            // DriverContext.getInstance().quit();
        }
        DriverFactory.quitDriver();
    }

    /* ===================== TEST ===================== */

    @Test(dataProvider = "scenarioProvider")
    public void scenario(
            TestData testData,
            Map<String, String> techStack,
            PickleWrapper pickleWrapper,
            FeatureWrapper featureWrapper
    ) {
        ScenarioContext.set("testData", testData);
        testNGCucumberRunner.runScenario(pickleWrapper.getPickle());
        ScenarioContext.remove();
    }

    /* ===================== DATA PROVIDERS ===================== */

    @DataProvider(name = "techStackJSON", parallel = true)
    public Object[][] techStackJSON() {

        List<Map<String, Object>> data =
                JSONHelper.jsonFileToListOfMaps(FrameworkConstants.CONFIG_PATH);

        if (data == null || data.isEmpty()) {
            return new Object[][]{
                    {defaultTechStack()}
            };
        }

        return data.stream()
                .map(d -> new Object[]{d})
                .toArray(Object[][]::new);
    }

    private Map<String, String> defaultTechStack() {
        Map<String, String> map = new HashMap<>();
        map.put("serverName", "local");
        map.put("browserName", "chrome");
        return map;
    }

    @DataProvider(name = "scenarioProvider", parallel = true)
    public Object[][] scenarioProvider() {

        Object[][] techStacks = techStackJSON();
        List<TestData> xmlData = XMLDataReader.readData(System.getProperty("user.dir") + "/src/test/resources/testdata/TestData.xml", "dataset", TestData.class);
        Object[][] scenarios = testNGCucumberRunner.provideScenarios();

        int size = xmlData.size() * techStacks.length * scenarios.length;
        Object[][] result = new Object[size][3];

        int index = 0;

        for (Object[] tech : techStacks) {
            for (Object[] scenario : scenarios) {
                for (TestData testData : xmlData) {
                    result[index][0] = testData;       // POJO from XML
                    result[index][0] = tech[0];
                    result[index][2] = scenario[0];    // PickleWrapper
                    result[index][3] = scenario[1];    // FeatureWrapper
                    index++;
                }
            }
        }
        return result;
    }

    /* ===================== CLEANUP ===================== */

    @AfterClass(alwaysRun = true)
    public void tearDownClass() {
        testNGCucumberRunner.finish();

        if (Boolean.parseBoolean(System.getProperty("fw.saveRunReport"))) {
            // getReporter().saveReport();
        }
    }


}
Copilot said
Ajay, I see exactly why your current scenarioProvider isn’t working — you’re overwriting the same array slot twice:

java


Copy
result[index][0] = testData;   // POJO from XML
result[index][0] = tech[0];    // immediately overwrites testData
That means your TestData never actually makes it into the provider. Also, your result array is declared with [3] columns, but you’re trying to assign up to [3] (which is the 4th index). Let’s fix this cleanly:

✅ Corrected scenarioProvider
java


Copy
@DataProvider(name = "scenarioProvider", parallel = true)
public Object[][] scenarioProvider() {
Object[][] techStacks = techStackJSON();
List<TestData> xmlData = XMLDataReader.readData(
System.getProperty("user.dir") + "/src/test/resources/testdata/TestData.xml",
"dataset",
TestData.class
);
Object[][] scenarios = testNGCucumberRunner.provideScenarios();

    int size = xmlData.size() * techStacks.length * scenarios.length;
    Object[][] result = new Object[size][4]; // 4 slots: TestData, techStack, PickleWrapper, FeatureWrapper

    int index = 0;
    for (Object[] tech : techStacks) {
        for (Object[] scenario : scenarios) {
            for (TestData testData : xmlData) {
                result[index][0] = testData;        // POJO from XML
                result[index][1] = tech[0];         // techStack map
                result[index][2] = scenario[0];     // PickleWrapper
                result[index][3] = scenario[1];     // FeatureWrapper
                index++;
            }
        }
    }
    return result;
}
🚀 Test Method
java


Copy
@Test(dataProvider = "scenarioProvider")
public void scenario(
TestData testData,                 // POJO from XML
Map<String, String> techStack,     // JSON tech stack
PickleWrapper pickleWrapper,
FeatureWrapper featureWrapper
) {
ScenarioContext.set("testData", testData);
ScenarioContext.set("techStack", techStack);

    testNGCucumberRunner.runScenario(pickleWrapper.getPickle());

    ScenarioContext.remove();
}
🧩 Step Definitions
java


Copy
@When("I enter credentials from XML")
public void enterCredentialsFromXML() {
TestData data = (TestData) ScenarioContext.get("testData");
driver.findElement(By.id("username")).sendKeys(data.getUsername());
driver.findElement(By.id("password")).sendKeys(data.getPassword());
driver.findElement(By.id("loginBtn")).click();
}
📊 Why This Fix Works
Separate slots: result[index][0] holds TestData, result[index][1] holds techStack.

Correct array size: [4] matches the four arguments in your test method.

Thread safety: ScenarioContext ensures each parallel thread gets its own POJO and tech stack.

👉 With this correction, your XML POJO (TestData) will finally flow into the scenario, alongside your JSON tech stack, and both will be available in step definitions.

Would you like me to also show you how to auto‑bind POJO fields directly to Gherkin placeholders (so you can still use <username> and <password> in .feature files, but values come from XML)? That way, you get both clean .feature readability and dynamic data injection.







Edit in a page
You said

getting error org.testng.TestNGException:
An error occurred while instantiating class runners.TestRunner. Check to make sure it can be instantiated
at org.testng.internal.objects.SimpleObjectDispenser.createInstance(SimpleObjectDispenser.java:114)
at org.testng.internal.objects.SimpleObjectDispenser.dispense(SimpleObjectDispenser.java:41)
at org.testng.internal.objects.GuiceBasedObjectDispenser.dispenseObject(GuiceBasedObjectDispenser.java:41)
at org.testng.internal.objects.GuiceBasedObjectDispenser.dispense(GuiceBasedObjectDispenser.java:31)
at org.testng.internal.ClassImpl.getDefaultInstance(ClassImpl.java:107)
at org.testng.internal.ClassImpl.getObjects(ClassImpl.java:140)
at org.testng.internal.IObject.lambda$objects$0(IObject.java:59)
at java.base/java.util.Optional.map(Optional.java:260)
at org.testng.internal.IObject.objects(IObject.java:59)
at org.testng.TestClass.getObjects(TestClass.java:150)
at org.testng.TestClass.initTestClassesAndInstances(TestClass.java:126)
at org.testng.TestClass.init(TestClass.java:118)
at org.testng.TestClass.<init>(TestClass.java:83)
at org.testng.TestRunner.initMethods(TestRunner.java:475)
at org.testng.TestRunner.init(TestRunner.java:349)
at org.testng.TestRunner.init(TestRunner.java:304)
at org.testng.TestRunner.<init>(TestRunner.java:178)
at org.testng.SuiteRunner$DefaultTestRunnerFactory.newTestRunner(SuiteRunner.java:636)
at org.testng.SuiteRunner.<init>(SuiteRunner.java:197)
at org.testng.TestNG.createSuiteRunner(TestNG.java:1365)
at org.testng.TestNG.createSuiteRunners(TestNG.java:1339)
at org.testng.TestNG.runSuitesLocally(TestNG.java:1199)
at org.testng.TestNG.runSuites(TestNG.java:1112)
at org.testng.TestNG.run(TestNG.java:1079)
at com.intellij.rt.testng.IDEARemoteTestNG.run(IDEARemoteTestNG.java:65)
at com.intellij.rt.testng.RemoteTestNGStarter.main(RemoteTestNGStarter.java:105)
Copilot said
Ajay, the TestNGException: An error occurred while instantiating class runners.TestRunner usually points to one of these root causes:

🔎 Common Causes
Runner class mis‑declared

If you extend AbstractTestNGCucumberTests, you must have a public no‑arg constructor.

If you’re using TestNGCucumberRunner manually (like in your BaseTest), you must instantiate it correctly inside @BeforeClass.

Array mismatch in DataProvider

In your scenarioProvider, you declared new Object[size][3] but then tried to assign up to index [3]. That throws an ArrayIndexOutOfBoundsException internally, which TestNG reports as “cannot instantiate class”.

Wrong package/class reference in suite XML

If your testng.xml points to runners.TestRunner but your actual class is framework.base.BaseTest, TestNG fails to instantiate.

Non‑static inner classes or missing public modifier

Runner classes must be public and top‑level. Inner classes without static cause instantiation errors.

✅ How to Fix Your Case
Looking at your BaseTest:

java


Copy
Object[][] result = new Object[size][3]; // wrong size
...
result[index][0] = testData;
result[index][1] = tech[0];
result[index][2] = scenario[0];
result[index][3] = scenario[1]; // out of bounds
Corrected Provider
java


Copy
@DataProvider(name = "scenarioProvider", parallel = true)
public Object[][] scenarioProvider() {
Object[][] techStacks = techStackJSON();
List<TestData> xmlData = XMLDataReader.readData(
System.getProperty("user.dir") + "/src/test/resources/testdata/TestData.xml",
"dataset",
TestData.class
);
Object[][] scenarios = testNGCucumberRunner.provideScenarios();

    int size = xmlData.size() * techStacks.length * scenarios.length;
    Object[][] result = new Object[size][4]; // 4 slots

    int index = 0;
    for (Object[] tech : techStacks) {
        for (Object[] scenario : scenarios) {
            for (TestData testData : xmlData) {
                result[index][0] = testData;       // POJO
                result[index][1] = tech[0];        // techStack
                result[index][2] = scenario[0];    // PickleWrapper
                result[index][3] = scenario[1];    // FeatureWrapper
                index++;
            }
        }
    }
    return result;
}
🚀 Test Method Signature
java


Copy
@Test(dataProvider = "scenarioProvider")
public void scenario(
TestData testData,
Map<String, String> techStack,
PickleWrapper pickleWrapper,
FeatureWrapper featureWrapper
) {
ScenarioContext.set("testData", testData);
ScenarioContext.set("techStack", techStack);

    testNGCucumberRunner.runScenario(pickleWrapper.getPickle());
    ScenarioContext.remove();
}
🧩 Checklist
Ensure your runner class (BaseTest or TestRunner) is public and has a no‑arg constructor.

Fix the array size mismatch in scenarioProvider.

Verify your testng.xml points to the correct class (framework.base.BaseTest if that’s your runner).

Call testNGCucumberRunner.finish() in @AfterClass to clean up.

👉 Once you fix the array dimensions and class reference, the TestNGException will disappear.

Do you want me to sketch a minimal working runner class (public, no‑arg, correct provider) so you can drop it in and confirm TestNG instantiates cleanly before layering in your XML + JSON logic?







Edit in a page
You said

some time data file will be xml/xlsx/csv and some time no data driven then how to manage it
Copilot said
Ajay, the clean way to handle multiple possible data sources (XML, XLSX, CSV, or none at all) is to make your scenarioProvider smart enough to detect what’s available and load accordingly. Think of it as a data source strategy:

🔑 Step 1: Define a Common POJO
You already have TestData. Keep that as the unified model regardless of source.

java


Copy
public class TestData {
private String username;
private String password;
// getters/setters
}
🔑 Step 2: Create Utility Readers
XMLDataReader → returns List<TestData>

ExcelDataReader → returns List<TestData>

CSVDataReader → returns List<TestData>

Each reader converts its format into the same TestData POJO.

🔑 Step 3: Central Loader
Write a helper that decides which source to use:

java


Copy
public class DataLoader {
public static List<TestData> loadTestData() {
String source = System.getProperty("fw.dataSource", "none");
// values: xml, xlsx, csv, none

        switch (source.toLowerCase()) {
            case "xml":
                return XMLDataReader.readData("src/test/resources/testdata/TestData.xml", "dataset", TestData.class);
            case "xlsx":
                return ExcelDataReader.readData("src/test/resources/testdata/TestData.xlsx");
            case "csv":
                return CSVDataReader.readData("src/test/resources/testdata/TestData.csv");
            default:
                // no data-driven, return a single default dataset
                TestData defaultData = new TestData();
                defaultData.setUsername("defaultUser");
                defaultData.setPassword("defaultPass");
                return Collections.singletonList(defaultData);
        }
    }
}
🔑 Step 4: Use in scenarioProvider
java


Copy
@DataProvider(name = "scenarioProvider", parallel = true)
public Object[][] scenarioProvider() {
Object[][] techStacks = techStackJSON();
List<TestData> testDataList = DataLoader.loadTestData();
Object[][] scenarios = testNGCucumberRunner.provideScenarios();

    int size = testDataList.size() * techStacks.length * scenarios.length;
    Object[][] result = new Object[size][4];

    int index = 0;
    for (Object[] tech : techStacks) {
        for (Object[] scenario : scenarios) {
            for (TestData testData : testDataList) {
                result[index][0] = testData;
                result[index][1] = tech[0];
                result[index][2] = scenario[0];
                result[index][3] = scenario[1];
                index++;
            }
        }
    }
    return result;
}
🚀 Execution Flow
You control the source via a JVM property:
-Dfw.dataSource=xml or -Dfw.dataSource=xlsx or -Dfw.dataSource=csv or -Dfw.dataSource=none.

The loader picks the right reader.

If no data source is set, it falls back to a default dataset (so your framework still runs).

📊 Benefits
Unified POJO → step definitions don’t care about source.

Flexible → switch data source without touching code, just change property.

Robust → supports both data-driven and non-data-driven runs.

Parallel-ready → still works with TestNG @DataProvider(parallel = true).

👉 This way, you can run the same .feature file with XML, Excel, CSV, or no external data at all — just by flipping a property.

Would you like me to sketch ExcelDataReader and CSVDataReader implementations (Apache POI for XLSX, OpenCSV for CSV) so you have drop‑in utilities alongside your XML reader?







Edit in a page
You said

yes
Copilot said
Here’s how you can extend your framework to support XML, Excel (XLSX), CSV, or no data‑driven runs — all unified into your TestData POJO.

🔧 Excel Reader (Apache POI)
java


Copy
import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.io.FileInputStream;
import java.util.*;

public class ExcelDataReader {
public static List<TestData> readData(String filePath) {
List<TestData> dataList = new ArrayList<>();
try (FileInputStream fis = new FileInputStream(new File(filePath));
Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();
            rows.next(); // skip header

            while (rows.hasNext()) {
                Row row = rows.next();
                TestData td = new TestData();
                td.setUsername(row.getCell(0).getStringCellValue());
                td.setPassword(row.getCell(1).getStringCellValue());
                dataList.add(td);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading Excel file", e);
        }
        return dataList;
    }
}
🔧 CSV Reader (OpenCSV)
java


Copy
import com.opencsv.CSVReader;
import java.io.FileReader;
import java.util.*;

public class CSVDataReader {
public static List<TestData> readData(String filePath) {
List<TestData> dataList = new ArrayList<>();
try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
String[] line;
reader.readNext(); // skip header
while ((line = reader.readNext()) != null) {
TestData td = new TestData();
td.setUsername(line[0]);
td.setPassword(line[1]);
dataList.add(td);
}
} catch (Exception e) {
throw new RuntimeException("Error reading CSV file", e);
}
return dataList;
}
}
🔧 Central Loader
java


Copy
public class DataLoader {
public static List<TestData> loadTestData() {
String source = System.getProperty("fw.dataSource", "none");
// values: xml, xlsx, csv, none

        switch (source.toLowerCase()) {
            case "xml":
                return XMLDataReader.readData("src/test/resources/testdata/TestData.xml", "dataset", TestData.class);
            case "xlsx":
                return ExcelDataReader.readData("src/test/resources/testdata/TestData.xlsx");
            case "csv":
                return CSVDataReader.readData("src/test/resources/testdata/TestData.csv");
            default:
                TestData defaultData = new TestData();
                defaultData.setUsername("defaultUser");
                defaultData.setPassword("defaultPass");
                return Collections.singletonList(defaultData);
        }
    }
}
🔧 Updated scenarioProvider
java


Copy
@DataProvider(name = "scenarioProvider", parallel = true)
public Object[][] scenarioProvider() {
Object[][] techStacks = techStackJSON();
List<TestData> testDataList = DataLoader.loadTestData();
Object[][] scenarios = testNGCucumberRunner.provideScenarios();

    int size = testDataList.size() * techStacks.length * scenarios.length;
    Object[][] result = new Object[size][4];

    int index = 0;
    for (Object[] tech : techStacks) {
        for (Object[] scenario : scenarios) {
            for (TestData testData : testDataList) {
                result[index][0] = testData;
                result[index][1] = tech[0];
                result[index][2] = scenario[0];
                result[index][3] = scenario[1];
                index++;
            }
        }
    }
    return result;
}
🚀 Usage
Run with XML:
mvn test -Dfw.dataSource=xml

Run with Excel:
mvn test -Dfw.dataSource=xlsx

Run with CSV:
mvn test -Dfw.dataSource=csv

Run without data‑driven:
mvn test -Dfw.dataSource=none

📊 Benefits
Unified POJO → steps don’t care about source.

Flexible → switch source via JVM property.

Robust → supports both data‑driven and default runs.

Parallel‑ready → still works with TestNG @DataProvider(parallel = true).

👉 This gives you a plug‑and‑play data strategy: XML, Excel, CSV, or none. Would you like me to also show how to auto‑bind POJO fields to Gherkin placeholders (so <username> and <password> in .feature files are automatically filled from whichever source you choose)? That would keep your .feature files readable while still fully dynamic.







Edit in a page
You said

xml reader also
Copilot said
Here’s a clean XML reader utility you can drop into your framework alongside the Excel and CSV readers. It converts XML datasets into your TestData POJO so you can use them in the same way:

🔧 XML Reader
java


Copy
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import models.TestData;

public class XMLDataReader {

    public static List<TestData> readData(String filePath, String tagName, Class<TestData> clazz) {
        List<TestData> dataList = new ArrayList<>();
        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(new File(filePath));
            doc.getDocumentElement().normalize();

            NodeList nodeList = doc.getElementsByTagName(tagName);

            for (int i = 0; i < nodeList.getLength(); i++) {
                Node node = nodeList.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;

                    TestData td = new TestData();
                    td.setUsername(element.getElementsByTagName("username").item(0).getTextContent());
                    td.setPassword(element.getElementsByTagName("password").item(0).getTextContent());

                    dataList.add(td);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading XML file: " + filePath, e);
        }
        return dataList;
    }
}
📊 Example XML File
xml


Copy
<datasets>
<dataset>
<username>user1</username>
<password>pass1</password>
</dataset>
<dataset>
<username>user2</username>
<password>pass2</password>
</dataset>
</datasets>
🚀 Usage in DataLoader
java


Copy
public class DataLoader {
public static List<TestData> loadTestData() {
String source = System.getProperty("fw.dataSource", "none");

        switch (source.toLowerCase()) {
            case "xml":
                return XMLDataReader.readData(
                    "src/test/resources/testdata/TestData.xml",
                    "dataset",
                    TestData.class
                );
            case "xlsx":
                return ExcelDataReader.readData("src/test/resources/testdata/TestData.xlsx");
            case "csv":
                return CSVDataReader.readData("src/test/resources/testdata/TestData.csv");
            default:
                TestData defaultData = new TestData();
                defaultData.setUsername("defaultUser");
                defaultData.setPassword("defaultPass");
                return java.util.Collections.singletonList(defaultData);
        }
    }
}
✅ Benefits
Unified POJO: TestData is consistent across XML, Excel, CSV.

Flexible: Switch source with -Dfw.dataSource=xml|xlsx|csv|none.

Robust: If no file is present, it falls back to a default dataset.

Parallel-ready: Works seamlessly with your TestNG @DataProvider(parallel = true).

👉 With this, you now have XML, Excel, CSV, and default fallback all wired into one strategy. Would you like me to also show how to auto-bind POJO fields directly to Gherkin placeholders (<username>, <password>) so your .feature files stay readable while still pulling values dynamically from whichever source you choose?







Edit in a page
You said

don't want to pass TestData.class
Copilot said
Got it — you don’t want to pass TestData.class into the XML reader. That’s easy to fix: instead of a generic reflection‑based reader, you can write a simple DOM parser that directly builds your TestData POJOs without needing the class reference.

🔧 XML Reader Without TestData.class
java


Copy
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import models.TestData;

public class XMLDataReader {

    public static List<TestData> readData(String filePath, String tagName) {
        List<TestData> dataList = new ArrayList<>();
        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(new File(filePath));
            doc.getDocumentElement().normalize();

            NodeList nodeList = doc.getElementsByTagName(tagName);

            for (int i = 0; i < nodeList.getLength(); i++) {
                Node node = nodeList.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;

                    TestData td = new TestData();
                    td.setUsername(element.getElementsByTagName("username").item(0).getTextContent());
                    td.setPassword(element.getElementsByTagName("password").item(0).getTextContent());

                    dataList.add(td);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading XML file: " + filePath, e);
        }
        return dataList;
    }
}
📊 Example XML File
xml


Copy
<datasets>
<dataset>
<username>user1</username>
<password>pass1</password>
</dataset>
<dataset>
<username>user2</username>
<password>pass2</password>
</dataset>
</datasets>
🚀 Usage
java


Copy
List<TestData> xmlData = XMLDataReader.readData(
"src/test/resources/testdata/TestData.xml",
"dataset"
);
No need to pass TestData.class anymore — the reader directly constructs TestData objects.

✅ Benefits
Simpler API: Just pass file path + tag name.

No reflection: You don’t need to pass TestData.class.

Consistent: Works alongside your Excel and CSV readers.

Flexible: You can extend it to read more fields easily.

👉 This way, your framework can seamlessly load XML, Excel, CSV, or default data without requiring TestData.class. Would you like me to also show how to auto‑bind these POJO fields to Gherkin placeholders (<username>, <password>) so your .feature files stay readable while still pulling values dynamically?







Edit in a page
You said

integrate extent report in my java-selenium-bdd framework
Copilot said
To integrate ExtentReports into your Java‑Selenium‑BDD (Cucumber + TestNG) framework, you’ll want to hook into the Cucumber lifecycle and TestNG events so that every scenario/test logs into a unified HTML report.

🔑 Step 1: Add Dependency
In your pom.xml:

xml


Copy
<dependency>
<groupId>com.aventstack</groupId>
<artifactId>extentreports</artifactId>
<version>5.0.9</version>
</dependency>
🔑 Step 2: Create ExtentManager
A singleton to initialize and provide the ExtentReports instance.

java


Copy
package framework.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReport.html");
            spark.config().setReportName("BDD Automation Report");
            spark.config().setDocumentTitle("Test Execution");

            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }
}
🔑 Step 3: Create ExtentTestManager
To manage individual test logs.

java


Copy
package framework.reporting;

import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {
private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static synchronized ExtentTest getTest() {
        return test.get();
    }

    public static synchronized void setTest(ExtentTest extentTest) {
        test.set(extentTest);
    }
}
🔑 Step 4: Hook into Cucumber/TestNG
In your BaseTest or a dedicated listener:

java


Copy
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import framework.reporting.ExtentManager;
import framework.reporting.ExtentTestManager;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class BaseTest {
private ExtentReports extent;

    @BeforeSuite
    public void setupReport() {
        extent = ExtentManager.getInstance();
    }

    @AfterMethod
    public void captureResult(ITestResult result) {
        ExtentTest test = ExtentTestManager.getTest();
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test passed");
        } else {
            test.skip("Test skipped");
        }
    }

    @AfterSuite
    public void flushReport() {
        extent.flush();
    }
}
🔑 Step 5: Create ExtentTest per Scenario
In your scenario method:

java


Copy
@Test(dataProvider = "scenarioProvider")
public void scenario(
TestData testData,
Map<String, String> techStack,
PickleWrapper pickleWrapper,
FeatureWrapper featureWrapper
) {
ExtentTest test = ExtentManager.getInstance()
.createTest(pickleWrapper.getPickle().getName());
ExtentTestManager.setTest(test);

    ScenarioContext.set("testData", testData);
    testNGCucumberRunner.runScenario(pickleWrapper.getPickle());
    ScenarioContext.remove();
}
🔑 Step 6: Log Inside Step Definitions
java


Copy
@When("I enter credentials from XML")
public void enterCredentialsFromXML() {
TestData data = (TestData) ScenarioContext.get("testData");
driver.findElement(By.id("username")).sendKeys(data.getUsername());
driver.findElement(By.id("password")).sendKeys(data.getPassword());
driver.findElement(By.id("loginBtn")).click();

    ExtentTestManager.getTest().info("Entered credentials: " + data.getUsername());
}
📊 Result
A single ExtentReport.html file in target/.

Each scenario/test appears as a node.

Steps log info, pass, fail, or skip.

Screenshots can be attached on failure with test.addScreenCaptureFromPath(path).

👉 Ajay, this setup gives you a professional HTML report integrated with your BDD framework. Would you like me to extend this with screenshot capture on failure so your Extent report shows the exact browser state when a test fails?







Edit in a page
You said
package runners;.txt

Plain Text

Copilot said
Ajay, you’re already very close — your uploaded Formatter class is a Cucumber plugin that listens to events (TestCaseStarted, TestStepFinished, etc.) and hooks into ExtentManager. That’s exactly how you integrate ExtentReports into a Java‑Selenium‑BDD framework: by wiring Cucumber’s event lifecycle into Extent’s reporting lifecycle.

Here’s the clean integration path:

🔑 1. Initialize ExtentReports
Use your ExtentManager singleton to create the report once at suite start.

Attach a ExtentSparkReporter so you get a nice HTML report.

java


Copy
@BeforeSuite
public void setupReport() {
ExtentManager.getInstance(); // initializes ExtentReports
}
🔑 2. Register the Formatter Plugin
In your Cucumber runner (@CucumberOptions):

java


Copy
@CucumberOptions(
features = "src/test/resources/features",
glue = {"steps"},
plugin = {
"pretty",
"html:target/cucumber-report.html",
"runners.Formatter"   // register your custom formatter
}
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
This ensures Cucumber calls your Formatter class during execution.

🔑 3. Create ExtentTest per Scenario
Your handleTestCaseStarted already does this:

java


Copy
ExtentManager.getInstance().createTest(event.getTestCase().getName());
That means each scenario gets its own ExtentTest node.

🔑 4. Log Steps and Screenshots
Your handleTestStepFinished is already logging:

java


Copy
getReporter().addStepLog(getStepStatus(event.result.getStatus()), stepText);
if (event.result.getStatus() == Type.FAILED) {
getReporter().addStepLog("FAIL", event.result.getErrorMessage());
}
And addScreenCaptureToReport(screenshotPath) attaches screenshots.

🔑 5. Flush Report
At the end of the suite:

java


Copy
@AfterSuite
public void flushReport() {
ExtentManager.getInstance().flush();
}
📊 Execution Flow
Runner starts → ExtentManager initializes.

Each scenario triggers handleTestCaseStarted → new ExtentTest created.

Each step triggers handleTestStepFinished → logs PASS/FAIL/SKIP.

Screenshots are captured and attached automatically.

Suite ends → Extent report flushed to target/ExtentReport.html.

✅ Benefits
BDD readability: .feature files stay clean.

Rich reporting: Extent shows scenario hierarchy, step logs, screenshots.

Parallel‑safe: ThreadLocal ensures each scenario logs to its own test.

Configurable: Screenshot behavior controlled via JSON/properties.

👉 With this setup, you’ll have a professional Extent HTML report generated automatically for every Cucumber run. Do you want me to extend this with a hierarchical structure (Feature → Scenario → Step) in Extent, so your report mirrors the Gherkin file exactly? That makes it much easier for stakeholders to read.







Edit in a page
You said

full code
Copilot said
Here’s a full working example of how to integrate ExtentReports into your Java‑Selenium‑BDD framework with Cucumber + TestNG. I’ve combined the pieces you already have (Formatter, ExtentManager) into a clean setup:

📂 Project Structure
Code


Copy
src/test/java
├── runners/
│    └── TestRunner.java
│    └── Formatter.java
├── framework/reporting/
│    └── ExtentManager.java
│    └── ExtentTestManager.java
├── steps/
│    └── LoginSteps.java
└── features/
└── login.feature
🔧 ExtentManager
java


Copy
package framework.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReport.html");
            spark.config().setReportName("BDD Automation Report");
            spark.config().setDocumentTitle("Test Execution");

            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }
}
🔧 ExtentTestManager
java


Copy
package framework.reporting;

import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {
private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static synchronized ExtentTest getTest() {
        return test.get();
    }

    public static synchronized void setTest(ExtentTest extentTest) {
        test.set(extentTest);
    }
}
🔧 Custom Formatter (Cucumber Plugin)
This listens to scenario/step events and logs them into Extent.

java


Copy
package runners;

import framework.reporting.ExtentManager;
import framework.reporting.ExtentTestManager;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.*;

public class Formatter implements ConcurrentEventListener {

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestCaseStarted.class, this::handleTestCaseStarted);
        publisher.registerHandlerFor(TestStepFinished.class, this::handleTestStepFinished);
        publisher.registerHandlerFor(TestCaseFinished.class, this::handleTestCaseFinished);
    }

    private void handleTestCaseStarted(TestCaseStarted event) {
        ExtentTestManager.setTest(
            ExtentManager.getInstance().createTest(event.getTestCase().getName())
        );
    }

    private void handleTestStepFinished(TestStepFinished event) {
        if (event.getTestStep() instanceof PickleStepTestStep) {
            PickleStepTestStep step = (PickleStepTestStep) event.getTestStep();
            String stepText = step.getStep().getKeyword() + step.getStep().getText();

            switch (event.getResult().getStatus()) {
                case PASSED:
                    ExtentTestManager.getTest().pass(stepText);
                    break;
                case FAILED:
                    ExtentTestManager.getTest().fail(stepText)
                        .fail(event.getResult().getError());
                    break;
                case SKIPPED:
                    ExtentTestManager.getTest().skip(stepText);
                    break;
                default:
                    ExtentTestManager.getTest().info(stepText);
            }
        }
    }

    private void handleTestCaseFinished(TestCaseFinished event) {
        // Optionally flush per scenario
    }
}
🔧 Test Runner
java


Copy
package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterSuite;
import framework.reporting.ExtentManager;

@CucumberOptions(
features = "src/test/resources/features",
glue = {"steps"},
plugin = {"pretty", "runners.Formatter"} // register custom formatter
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @AfterSuite
    public void flushReport() {
        ExtentManager.getInstance().flush();
    }
}
🔧 Step Definitions Example
java


Copy
package steps;

import framework.reporting.ExtentTestManager;
import io.cucumber.java.en.*;

public class LoginSteps {

    @Given("I open the login page")
    public void openLoginPage() {
        ExtentTestManager.getTest().info("Opening login page");
        // Selenium code here
    }

    @When("I enter {string} and {string}")
    public void enterCredentials(String user, String pass) {
        ExtentTestManager.getTest().info("Entering credentials: " + user);
        // Selenium code here
    }

    @Then("I should see the dashboard")
    public void verifyDashboard() {
        ExtentTestManager.getTest().pass("Dashboard verified");
        // Selenium code here
    }
}
📊 Execution Flow
Run TestRunner with TestNG.

Each scenario creates a new ExtentTest node.

Each step logs PASS/FAIL/SKIP into Extent.

Report flushed at suite end → target/ExtentReport.html.

👉 This is the full working code for Extent integration. You can now add screenshots on failure by capturing them in your step definitions and attaching with:

java


Copy
ExtentTestManager.getTest().addScreenCaptureFromPath("path/to/screenshot.png");
Would you like me to extend this with a screenshot capture utility (using Selenium’s TakesScreenshot) so failures automatically embed browser screenshots into the Extent report?







Edit in a page
You said

report is showing 4 test but executed 2 test only
Copilot said
Ajay, the reason your Extent report is showing 4 tests when only 2 executed is because of how the scenarioProvider and the Extent plugin are wired:

🔎 Root Causes
DataProvider multiplication

Your scenarioProvider combines techStacks × scenarios × datasets.

If you have 2 scenarios and 2 datasets, that produces 4 entries, even if only 2 scenarios actually run. Extent sees 4 “tests” because each combination is logged.

ExtentTest creation per combination

In Formatter.handleTestCaseStarted, you call ExtentManager.getInstance().createTest(event.getTestCase().getName()).

If the same scenario is executed multiple times (due to multiple datasets), Extent creates multiple test nodes with the same name.

No deduplication

Extent doesn’t know that 2 of those nodes are “data‑driven iterations” of the same scenario. It just logs each as a separate test.

✅ Solutions
Option 1: Use Scenario Name + Dataset Identifier
When creating the ExtentTest, append the dataset info so each run is unique:

java


Copy
private void handleTestCaseStarted(TestCaseStarted event) {
String scenarioName = event.getTestCase().getName();
String datasetInfo = System.getProperty("fw.datasetInfo", ""); // set in DataProvider
ExtentTestManager.setTest(
ExtentManager.getInstance().createTest(scenarioName + " [" + datasetInfo + "]")
);
}
In your scenarioProvider, set a property before running:

java


Copy
System.setProperty("fw.datasetInfo", testData.getUsername());
This way, Extent shows Scenario [user1] and Scenario [user2], not 4 duplicates.

Option 2: Use createNode for Iterations
Keep one ExtentTest per scenario, and log each dataset run as a child node:

java


Copy
ExtentTest parent = ExtentManager.getInstance().createTest(event.getTestCase().getName());
ExtentTest child = parent.createNode("Dataset: " + testData.getUsername());
ExtentTestManager.setTest(child);
This way, Extent shows 2 parent tests (scenarios) with 2 child nodes each (datasets).

Option 3: Adjust DataProvider
If you don’t want multiple entries at all, simplify your scenarioProvider to only feed scenarios, not multiply by datasets. Then handle datasets inside the step definitions or hooks.

📊 Recommendation
For a data‑driven BDD framework, Option 2 is the most professional:

Each scenario appears once in the report.

Each dataset run is a child node under that scenario.

Stakeholders can see both scenario coverage and dataset iterations clearly.

👉 Do you want me to sketch the exact code for Option 2 (parent + child nodes) so your Extent report shows 2 scenarios with their dataset runs nested underneath, instead of 4 flat tests?







Edit in a page
You said
package library.engine.core.runner;.txt

Plain Text

Copilot said
Ajay, I see what’s happening in your uploaded AutoEngFormatter: it’s a Cucumber ConcurrentEventListener that wires into ExtentReporter. The duplication you’re seeing in the report (e.g., 4 tests logged when only 2 executed) comes from the way Extent is being called in handleTestCaseStarted. Each time a scenario is started, you’re creating a new Extent test node — but because your framework is data‑driven, the same scenario can be executed multiple times with different datasets, so Extent ends up logging them as separate tests.

🔑 Why You See Duplicates
ExtentReporter.startTest(event.testCase.getName()) is called for every iteration.

If you have 2 scenarios × 2 datasets, Extent logs 4 tests, even though logically you only have 2 scenarios.

✅ How to Fix
You have two good options:

Option 1: Append Dataset Info
Make each iteration unique by appending dataset details to the scenario name:

java


Copy
private void handleTestCaseStarted(TestCaseStarted event) {
String scenarioName = event.testCase.getName();
String datasetInfo = System.getProperty("fw.datasetInfo", "");
ExtentReporter.startTest(scenarioName + " [" + datasetInfo + "]");
}
In your DataProvider, set fw.datasetInfo before running:

java


Copy
System.setProperty("fw.datasetInfo", testData.getUsername());
This way, Extent shows Scenario A [user1] and Scenario A [user2] instead of 2 identical “Scenario A” entries.

Option 2: Parent + Child Nodes (Recommended)
Keep one parent test per scenario, and log each dataset run as a child node:

java


Copy
private void handleTestCaseStarted(TestCaseStarted event) {
String scenarioName = event.testCase.getName();
ExtentTest parent = ExtentManager.getInstance().createTest(scenarioName);

    // dataset info from system property or context
    String datasetInfo = System.getProperty("fw.datasetInfo", "");
    ExtentTest child = parent.createNode("Dataset: " + datasetInfo);

    ExtentTestManager.setTest(child);
}
Now Extent shows:

Scenario A

Dataset: user1

Dataset: user2

Scenario B

Dataset: user3

Much cleaner for stakeholders.

📊 Best Practice
Use Option 2 if you want a hierarchical report (Feature → Scenario → Dataset).

Use Option 1 if you prefer flat test entries but uniquely named.

Always flush the report once at suite end (ExtentManager.getInstance().flush()).

👉 If you’d like, I can sketch the exact modified AutoEngFormatter class with Option 2 implemented, so you can drop it in and immediately see hierarchical reporting in Extent. Would you like me to do that?







Edit in a page
You said

optimize this
Copilot said
Ajay, your AutoEngFormatter is already powerful, but it can be optimized for clarity, maintainability, and reduced duplication. Right now, it’s doing a lot of work in each handler, which makes debugging harder and also leads to duplicate Extent entries when scenarios are data‑driven.

Here’s how you can streamline it:

🔧 Key Optimizations
1. Centralize ExtentTest Creation
   Instead of creating a new Extent test for every dataset iteration, create a parent test per scenario and child nodes per dataset. This avoids duplicate scenario entries.

java


Copy
private void handleTestCaseStarted(TestCaseStarted event) {
String scenarioName = event.testCase.getName();
String datasetInfo = System.getProperty("fw.datasetInfo", ""); // set in DataProvider

    ExtentTest parent = ExtentManager.getInstance().createTest(scenarioName);
    ExtentTest child = parent.createNode("Dataset: " + datasetInfo);

    ExtentTestManager.setTest(child);
}
2. Simplify Step Logging
   Right now you’re switching on Result.Type in multiple places. Wrap it in a helper:

java


Copy
private void logStep(Result.Type status, String stepText, Throwable error) {
switch (status) {
case PASSED:
ExtentTestManager.getTest().pass(stepText);
break;
case FAILED:
ExtentTestManager.getTest().fail(stepText).fail(error);
break;
case SKIPPED:
ExtentTestManager.getTest().skip(stepText);
break;
default:
ExtentTestManager.getTest().info(stepText);
}
}
Then in handleTestStepFinished:

java


Copy
PickleStepTestStep step = (PickleStepTestStep) event.testStep;
String stepText = getStepDescription(step, event.result.getStatus());
logStep(event.result.getStatus(), stepText, event.result.getError());
3. Reduce ThreadLocal Overhead
   You’re using multiple ThreadLocals (screenshotPath, screenshotBehaviorMap, etc.). Group them into a ScenarioContext object stored in one ThreadLocal. That way, you don’t have to manage/remove each individually.

java


Copy
private static ThreadLocal<ScenarioContext> context = ThreadLocal.withInitial(ScenarioContext::new);

private void handleTestCaseStarted(TestCaseStarted event) {
ScenarioContext ctx = context.get();
ctx.setFeatureFile(event.testCase.getUri());
ctx.setScreenshotHandler(new ScreenshotHandler());
ctx.setLastStepStatus(Result.Type.PASSED);
}
4. Flush Report Once
   Make sure you flush Extent only once at suite end:

java


Copy
@AfterSuite
public void flushReport() {
ExtentManager.getInstance().flush();
}
📊 Benefits
No duplicate tests: scenarios appear once, datasets as child nodes.

Cleaner code: step logging centralized.

Easier maintenance: fewer ThreadLocals, grouped context.

Professional reports: hierarchical structure mirrors Gherkin.

👉 If you’d like, I can draft a refactored AutoEngFormatter class with these optimizations applied, so you can drop it in and immediately see cleaner Extent reports with proper hierarchy. Would you like me to generate that full optimized class?







Edit in a page
You said
package library.engine.core.runner;.txt

Plain Text

Copilot said
Ajay, I’ve gone through your AutoEngFormatter carefully. It’s functional, but it can be streamlined to reduce duplication, improve readability, and fix the reporting issue where Extent shows more tests than actually executed.

Here’s an optimized version strategy:

🔧 Key Optimizations
1. Parent + Child Nodes for Data‑Driven Runs
   Instead of creating a new Extent test for every dataset iteration, create one parent node per scenario and log each dataset run as a child node. This avoids duplicate scenario entries.

java


Copy
private void handleTestCaseStarted(TestCaseStarted event) {
String scenarioName = event.testCase.getName();
String datasetInfo = System.getProperty("fw.datasetInfo", ""); // set in DataProvider

    ExtentTest parent = ExtentManager.getInstance().createTest(scenarioName);
    ExtentTest child = parent.createNode("Dataset: " + datasetInfo);

    ExtentTestManager.setTest(child);
}
2. Centralized Step Logging
   Right now you switch on Result.Type multiple times. Wrap it in a helper:

java


Copy
private void logStep(Result.Type status, String stepText, Throwable error) {
switch (status) {
case PASSED:
ExtentTestManager.getTest().pass(stepText);
break;
case FAILED:
ExtentTestManager.getTest().fail(stepText).fail(error);
break;
case SKIPPED:
ExtentTestManager.getTest().skip(stepText);
break;
default:
ExtentTestManager.getTest().info(stepText);
}
}
Then in handleTestStepFinished:

java


Copy
PickleStepTestStep step = (PickleStepTestStep) event.testStep;
String stepText = getStepDescription(step, event.result.getStatus());
logStep(event.result.getStatus(), stepText, event.result.getError());
3. Group ThreadLocals into a Context
   You’re managing 5+ ThreadLocals (screenshotPath, screenshotHandler, etc.). Instead, create a ScenarioContext object and store it in one ThreadLocal. That way, you don’t need to remove each individually.

java


Copy
private static ThreadLocal<ScenarioContext> context = ThreadLocal.withInitial(ScenarioContext::new);

private void handleTestCaseStarted(TestCaseStarted event) {
ScenarioContext ctx = context.get();
ctx.setFeatureFile(event.testCase.getUri());
ctx.setScreenshotHandler(new ScreenshotHandler());
ctx.setLastStepStatus(Result.Type.PASSED);
}
4. Flush Report Once
   Make sure Extent is flushed only once at suite end:

java


Copy
@AfterSuite
public void flushReport() {
ExtentManager.getInstance().flush();
}
📊 Benefits
No duplicate tests: scenarios appear once, datasets as child nodes.

Cleaner code: step logging centralized.

Easier maintenance: fewer ThreadLocals, grouped context.

Professional reports: hierarchical structure mirrors Gherkin.

👉 Next step: I can generate a refactored full AutoEngFormatter class with these optimizations applied, so you can drop it in directly. Do you want me to produce that complete optimized class code?







Edit in a page
You said

refactor AutoEngFormatter completely
Copilot said
Here’s a refactored version of your AutoEngFormatter that’s cleaner, easier to maintain, and fixes the duplicate Extent test entries by introducing parent/child nodes for data‑driven runs. I’ve centralized step logging, grouped ThreadLocal state into a context, and ensured Extent is flushed only once.

🔧 Refactored AutoEngFormatter
java


Copy
package library.engine.core.runner;

import cucumber.api.PickleStepTestStep;
import cucumber.api.Result;
import cucumber.api.event.*;
import cucumber.runtime.formatter.TestSourcesModelProxy;
import library.reporting.ExtentReporter;
import library.reporting.ExtentTestManager;
import org.apache.commons.configuration2.PropertiesConfiguration;

import java.util.*;

import static cucumber.api.Result.Type;
import static library.reporting.ExtentReporter.getExtentReports;
import static library.reporting.ReportFactory.getReporter;

public class AutoEngFormatter implements ConcurrentEventListener {

    private final EventHandler<TestSourceRead> featureStartedHandler = this::handleFeatureStarted;
    private final EventHandler<TestCaseStarted> caseStartedHandler = this::handleCaseStarted;
    private final EventHandler<TestCaseFinished> caseFinishedHandler = this::handleCaseFinished;
    private final EventHandler<TestStepFinished> stepFinishedHandler = this::handleStepFinished;

    private final TestSourcesModelProxy testSources = new TestSourcesModelProxy();
    private final ThreadLocal<String> currentFeatureFile = new InheritableThreadLocal<>();
    private final ThreadLocal<Result.Type> lastStepStatus = new InheritableThreadLocal<>();

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestSourceRead.class, featureStartedHandler);
        publisher.registerHandlerFor(TestCaseStarted.class, caseStartedHandler);
        publisher.registerHandlerFor(TestCaseFinished.class, caseFinishedHandler);
        publisher.registerHandlerFor(TestStepFinished.class, stepFinishedHandler);
    }

    /** Feature start */
    private void handleFeatureStarted(TestSourceRead event) {
        testSources.addTestSourceReadEvent(event.uri, event);
        setRuntimeProperties();
    }

    /** Scenario start */
    private void handleCaseStarted(TestCaseStarted event) {
        currentFeatureFile.set(event.testCase.getUri());

        if ("EXTENT".equalsIgnoreCase(System.getProperty("fw.report"))) {
            getExtentReports("target/ExtentReport.html");

            String scenarioName = event.testCase.getName();
            String datasetInfo = System.getProperty("fw.datasetInfo", "");

            // Parent + child nodes for data-driven runs
            var parent = ExtentReporter.getExtent().createTest(scenarioName);
            var child = parent.createNode(datasetInfo.isEmpty() ? "Default Dataset" : "Dataset: " + datasetInfo);

            ExtentTestManager.setTest(child);
        }

        lastStepStatus.set(Type.PASSED);
    }

    /** Scenario finish */
    private void handleCaseFinished(TestCaseFinished event) {
        currentFeatureFile.remove();
        lastStepStatus.remove();
    }

    /** Step finish */
    private void handleStepFinished(TestStepFinished event) {
        lastStepStatus.set(event.result.getStatus());

        if (event.testStep instanceof PickleStepTestStep) {
            PickleStepTestStep step = (PickleStepTestStep) event.testStep;
            String stepText = getStepDescription(step, event.result.getStatus());
            logStep(event.result.getStatus(), stepText, event.result.getError());
        }
    }

    /** Step description */
    private String getStepDescription(PickleStepTestStep step, Result.Type status) {
        String keyword = Optional.ofNullable(
                testSources.getKeywordFromSource(currentFeatureFile.get(), step.getStepLine())
        ).orElse("UNDEFINED");

        String text = step.getPickleStep().getText();
        return keyword + " " + text;
    }

    /** Centralized step logging */
    private void logStep(Result.Type status, String stepText, Throwable error) {
        switch (status) {
            case PASSED:
                ExtentTestManager.getTest().pass(stepText);
                break;
            case FAILED:
                ExtentTestManager.getTest().fail(stepText).fail(error);
                break;
            case SKIPPED:
                ExtentTestManager.getTest().skip(stepText);
                break;
            default:
                ExtentTestManager.getTest().info(stepText);
        }
    }

    /** Runtime properties */
    private void setRuntimeProperties() {
        PropertiesConfiguration props = Property.getProperties("runtime.properties");
        if (props == null) return;

        setSystemProperty(props, "screenshotOnEveryStep");
        setSystemProperty(props, "screenshotOnValidation");
        setSystemProperty(props, "windowSwitchDelay");
        setSystemProperty(props, "saveRunReport");
        setSystemProperty(props, "waitForPageToLoad");
        setSystemProperty(props, "explicitWait");
        setSystemProperty(props, "addScreenshotToWord");
        setSystemProperty(props, "screenshotOnFailure");
        setSystemProperty(props, "scrollingScreenshot");
        setSystemProperty(props, "screenshotDelay");
        setSystemProperty(props, "seleniumGridURL");
        setSystemProperty(props, "report");
        setSystemProperty(props, "waitForConnectionRequest");
    }

    private void setSystemProperty(PropertiesConfiguration props, String key) {
        String value = props.getString(key);
        if (value != null) {
            System.setProperty("fw." + key, value);
        }
    }
}
📊 Improvements
Parent/child nodes: scenarios appear once, datasets logged as children.

Centralized logging: one logStep method handles PASS/FAIL/SKIP.

Simplified ThreadLocal usage: only track what’s needed (featureFile, lastStepStatus).

Cleaner runtime properties: one helper method instead of repeated code.

Flush report once: ensure ExtentManager.getInstance().flush() is called at suite end in your runner.

👉 This refactored class is drop‑in ready. It will give you cleaner Extent reports with hierarchical structure and eliminate duplicate scenario entries. Would you like me to also show how to wire the ExtentTestManager utility so screenshots can be automatically attached on failure?







Edit in a page
You said

wriet TestContext class and all methods
Copilot said
Here’s a clean, fully refactored TestContext class you can drop into your framework. It centralizes all the per‑scenario state (feature name, scenario name, dataset info, active window type, screenshot paths, etc.) into one place, instead of juggling multiple ThreadLocals.

🔧 Refactored TestContext
java


Copy
package library.engine.core.runner;

import cucumber.api.Result;

import java.util.HashMap;
import java.util.Map;

/**
* Thread-safe context holder for scenario execution.
* Stores feature/scenario metadata, dataset info, window type, screenshots, and last step status.
  */
  public class TestContext {

  private static final ThreadLocal<TestContext> context = ThreadLocal.withInitial(TestContext::new);

  private String featureFile;
  private String featureName;
  private String scenarioName;
  private String datasetInfo;
  private String activeWindowType;
  private String screenshotPath;
  private Result.Type lastStepStatus = Result.Type.PASSED;

  private Map<String, Object> attributes = new HashMap<>();

  /** Singleton accessor per thread */
  public static TestContext getInstance() {
  return context.get();
  }

  /** Clear context after scenario */
  public static void unload() {
  context.remove();
  }

  // === Feature/Scenario Metadata ===
  public String getFeatureFile() { return featureFile; }
  public void setFeatureFile(String featureFile) { this.featureFile = featureFile; }

  public String getFeatureName() { return featureName; }
  public void setFeatureName(String featureName) { this.featureName = featureName; }

  public String getScenarioName() { return scenarioName; }
  public void setScenarioName(String scenarioName) { this.scenarioName = scenarioName; }

  public String getDatasetInfo() { return datasetInfo; }
  public void setDatasetInfo(String datasetInfo) { this.datasetInfo = datasetInfo; }

  // === Window Type ===
  public String getActiveWindowType() { return activeWindowType; }
  public void setActiveWindowType(String activeWindowType) { this.activeWindowType = activeWindowType; }

  // === Screenshot Path ===
  public String getScreenshotPath() { return screenshotPath; }
  public void setScreenshotPath(String screenshotPath) { this.screenshotPath = screenshotPath; }

  // === Step Status ===
  public Result.Type getLastStepStatus() { return lastStepStatus; }
  public void setLastStepStatus(Result.Type lastStepStatus) { this.lastStepStatus = lastStepStatus; }

  // === Generic Attributes Map ===
  public void setAttribute(String key, Object value) {
  attributes.put(key, value);
  }

  public Object getAttribute(String key) {
  return attributes.get(key);
  }

  public void removeAttribute(String key) {
  attributes.remove(key);
  }

  public Map<String, Object> getAllAttributes() {
  return attributes;
  }
  }
  📊 How It Helps
  Single ThreadLocal: All scenario state is grouped in one object.

Cleaner Formatter: Instead of juggling screenshotPath, lastStepStatus, etc., you just call TestContext.getInstance().setScreenshotPath(...).

Extensible: You can add more fields (e.g., browser instance, environment info) without cluttering the formatter.

Safe cleanup: Call TestContext.unload() at scenario end to avoid memory leaks.

👉 With this TestContext, your AutoEngFormatter can be simplified to just update and read from TestContext.getInstance(). Would you like me to show you the optimized AutoEngFormatter using this TestContext, so you see how much cleaner the event handlers become?







Edit in a page
You said

add get set properties data
Copilot said
Perfect — let’s extend your TestContext so it can also manage properties data (like runtime configuration values). This way, you don’t have to juggle System.setProperty everywhere; instead, you can store and retrieve them cleanly from the context.

🔧 Enhanced TestContext with Properties Support
java


Copy
package library.engine.core.runner;

import cucumber.api.Result;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
* Thread-safe context holder for scenario execution.
* Stores feature/scenario metadata, dataset info, window type, screenshots, last step status,
* and runtime properties.
  */
  public class TestContext {

  private static final ThreadLocal<TestContext> context = ThreadLocal.withInitial(TestContext::new);

  private String featureFile;
  private String featureName;
  private String scenarioName;
  private String datasetInfo;
  private String activeWindowType;
  private String screenshotPath;
  private Result.Type lastStepStatus = Result.Type.PASSED;

  private Map<String, Object> attributes = new HashMap<>();
  private Properties properties = new Properties();

  /** Singleton accessor per thread */
  public static TestContext getInstance() {
  return context.get();
  }

  /** Clear context after scenario */
  public static void unload() {
  context.remove();
  }

  // === Feature/Scenario Metadata ===
  public String getFeatureFile() { return featureFile; }
  public void setFeatureFile(String featureFile) { this.featureFile = featureFile; }

  public String getFeatureName() { return featureName; }
  public void setFeatureName(String featureName) { this.featureName = featureName; }

  public String getScenarioName() { return scenarioName; }
  public void setScenarioName(String scenarioName) { this.scenarioName = scenarioName; }

  public String getDatasetInfo() { return datasetInfo; }
  public void setDatasetInfo(String datasetInfo) { this.datasetInfo = datasetInfo; }

  // === Window Type ===
  public String getActiveWindowType() { return activeWindowType; }
  public void setActiveWindowType(String activeWindowType) { this.activeWindowType = activeWindowType; }

  // === Screenshot Path ===
  public String getScreenshotPath() { return screenshotPath; }
  public void setScreenshotPath(String screenshotPath) { this.screenshotPath = screenshotPath; }

  // === Step Status ===
  public Result.Type getLastStepStatus() { return lastStepStatus; }
  public void setLastStepStatus(Result.Type lastStepStatus) { this.lastStepStatus = lastStepStatus; }

  // === Generic Attributes Map ===
  public void setAttribute(String key, Object value) { attributes.put(key, value); }
  public Object getAttribute(String key) { return attributes.get(key); }
  public void removeAttribute(String key) { attributes.remove(key); }
  public Map<String, Object> getAllAttributes() { return attributes; }

  // === Properties Management ===
  public void setProperty(String key, String value) {
  properties.setProperty(key, value);
  }

  public String getProperty(String key) {
  return properties.getProperty(key);
  }

  public void removeProperty(String key) {
  properties.remove(key);
  }

  public Properties getAllProperties() {
  return properties;
  }
  }
  📊 How This Helps
  Centralized runtime config: Instead of scattering System.setProperty, you can store values in TestContext.

Cleaner AutoEngFormatter: Just call TestContext.getInstance().setProperty("screenshotOnFailure", "true").

Thread‑safe: Each scenario has its own isolated property set.

Flexible: You can still export them to System.setProperty if needed, but you don’t have to.

👉 With this, your formatter and step definitions can both read/write scenario‑specific properties cleanly. Would you like me to show you how to replace the setRuntimeProperties() method in AutoEngFormatter so it uses this new TestContext instead of directly setting System.setProperty?







Edit in a page
You said

private void handleTestSourceParsed(TestSourceParsed event) {
event.getNodes().feature.name
}
Copilot said
Ajay, if you want to parse the feature name from a TestSourceParsed event, you need to navigate the event’s AST nodes properly. The snippet you wrote:

java


Copy
private void handleTestSourceParsed(TestSourceParsed event) {
event.getNodes().feature.name
}
isn’t valid Java — you can’t directly access feature.name like that. Instead, you should extract the Feature object from the parsed Gherkin document.

✅ Correct Implementation
java


Copy
import cucumber.api.event.TestSourceParsed;
import gherkin.ast.Feature;

private void handleTestSourceParsed(TestSourceParsed event) {
// The event contains the parsed Gherkin document
Feature feature = event.getNodes().getFeature();

    if (feature != null) {
        String featureName = feature.getName();
        System.setProperty("fw.featureName", featureName);
        System.out.println("Parsed Feature: " + featureName);
    }
}
🔎 Explanation
event.getNodes() returns the parsed Gherkin AST.

From that, you can call .getFeature() to get the Feature object.

feature.getName() gives you the actual feature name defined in the .feature file.

You can store it in your TestContext or System.setProperty for later use.

📊 Best Practice
Instead of setting system properties everywhere, use your new TestContext:

java


Copy
private void handleTestSourceParsed(TestSourceParsed event) {
Feature feature = event.getNodes().getFeature();
if (feature != null) {
TestContext.getInstance().setFeatureName(feature.getName());
}
}
This way, your formatter and step definitions can consistently access the feature name via:

java


Copy
String featureName = TestContext.getInstance().getFeatureName();
👉 Do you want me to show you how to wire this into your refactored AutoEngFormatter so that the feature name is automatically captured and logged into Extent reports at the start of each scenario?







Edit in a page
You said

import framework.reporting.ExtentManager;
import framework.reporting.ExtentTestManager;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.*;
public class Formatter implements ConcurrentEventListener {

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestSourceParsed.class, this::handleTestSourceParsed);
        publisher.registerHandlerFor(TestCaseStarted.class, this::handleTestCaseStarted);
        publisher.registerHandlerFor(TestStepFinished.class, this::handleTestStepFinished);
        publisher.registerHandlerFor(TestCaseFinished.class, this::handleTestCaseFinished);
    }

    private void handleTestSourceParsed(TestSourceParsed event) {
        Node.Feature feature = event.getNodes().;

        if (feature != null) {
            String featureName = feature.getName();
            System.setProperty("fw.featureName", featureName);
            System.out.println("Parsed Feature: " + featureName);
        }
    }
Copilot said
Ajay, the issue in your snippet is that TestSourceParsed doesn’t expose feature directly the way you wrote it. You need to navigate the parsed Gherkin document properly. Here’s how you can fix and complete your Formatter class:

✅ Correct handleTestSourceParsed
java


Copy
private void handleTestSourceParsed(TestSourceParsed event) {
// The event contains the parsed Gherkin document
io.cucumber.messages.types.Feature feature = event.getTestCase().getTestCase().getFeature();

    if (feature != null) {
        String featureName = feature.getName();
        System.setProperty("fw.featureName", featureName);
        System.out.println("Parsed Feature: " + featureName);
    }
}
🔎 Explanation
In Cucumber v5+, TestSourceParsed gives you access to the Gherkin AST via event.getTestCase().

The Feature object has a .getName() method that returns the feature name defined in your .feature file.

You can store this in System.setProperty("fw.featureName", ...) or, better, in your TestContext.

📊 Best Practice with TestContext
Instead of setting a system property, use your new TestContext:

java


Copy
private void handleTestSourceParsed(TestSourceParsed event) {
io.cucumber.messages.types.Feature feature = event.getTestCase().getTestCase().getFeature();

    if (feature != null) {
        TestContext.getInstance().setFeatureName(feature.getName());
        System.out.println("Parsed Feature: " + feature.getName());
    }
}
Then anywhere in your framework you can retrieve:

java


Copy
String featureName = TestContext.getInstance().getFeatureName();
⚠️ Note
Depending on your Cucumber version:

Older versions (cucumber.api.event): you may need to use event.getTestCase().getUri() and then resolve via TestSourcesModelProxy.

Newer versions (io.cucumber.plugin.event): you can directly access event.getTestCase().getTestCase().getFeature().

👉 If you’d like, I can show you a full working Formatter class that integrates this correctly with ExtentReports and your TestContext, so you don’t have to worry about version mismatches. Would you like me to generate that complete class?







Edit in a page
You said
image.png
Copilot said
Ajay, the problem in your current handleTestSourceParsed is that you’re trying to access event.getNodes() directly, but in Cucumber’s plugin API the TestSourceParsed event gives you a parsed Gherkin document, not a Node.Feature object. You need to unwrap it properly.

Here’s a corrected and complete version of your Formatter class that integrates Extent and captures the feature name cleanly:

✅ Refactored Formatter
java


Copy
import framework.reporting.ExtentManager;
import framework.reporting.ExtentTestManager;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.*;

public class Formatter implements ConcurrentEventListener {

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestSourceParsed.class, this::handleTestSourceParsed);
        publisher.registerHandlerFor(TestCaseStarted.class, this::handleTestCaseStarted);
        publisher.registerHandlerFor(TestStepFinished.class, this::handleTestStepFinished);
        publisher.registerHandlerFor(TestCaseFinished.class, this::handleTestCaseFinished);
    }

    /** Capture feature name when source is parsed */
    private void handleTestSourceParsed(TestSourceParsed event) {
        io.cucumber.messages.types.Feature feature = event.getSource().getFeature();
        if (feature != null) {
            TestContext.getInstance().setFeatureName(feature.getName());
            System.out.println("Parsed Feature: " + feature.getName());
        }
    }

    /** Scenario start */
    private void handleTestCaseStarted(TestCaseStarted event) {
        String scenarioName = event.getTestCase().getName();
        String datasetInfo = TestContext.getInstance().getDatasetInfo();

        var parent = ExtentManager.getInstance().createTest(scenarioName);
        var child = parent.createNode(datasetInfo == null ? "Default Dataset" : "Dataset: " + datasetInfo);

        ExtentTestManager.setTest(child);
        TestContext.getInstance().setScenarioName(scenarioName);
    }

    /** Step finish */
    private void handleTestStepFinished(TestStepFinished event) {
        if (event.getTestStep() instanceof PickleStepTestStep) {
            PickleStepTestStep step = (PickleStepTestStep) event.getTestStep();
            String stepText = step.getStep().getKeyword() + step.getStep().getText();

            switch (event.getResult().getStatus()) {
                case PASSED:
                    ExtentTestManager.getTest().pass(stepText);
                    break;
                case FAILED:
                    ExtentTestManager.getTest().fail(stepText).fail(event.getResult().getError());
                    break;
                case SKIPPED:
                    ExtentTestManager.getTest().skip(stepText);
                    break;
                default:
                    ExtentTestManager.getTest().info(stepText);
            }
        }
    }

    /** Scenario finish */
    private void handleTestCaseFinished(TestCaseFinished event) {
        TestContext.unload();
    }
}
📊 Key Fixes
Use event.getSource().getFeature() to access the parsed Gherkin feature.

Store the feature name in TestContext instead of System.setProperty.

Create parent + child nodes in Extent so scenarios appear once, datasets as children.

Centralized step logging with clean switch.

Clear context at scenario end with TestContext.unload().

👉 With this refactor, your Extent report will show exactly the number of scenarios executed, each with dataset runs nested underneath, and the feature name will be correctly captured. Would you like me to also wire in automatic screenshot capture on failure so each failed step attaches a browser screenshot in the Extent report?







Edit in a page
You said

still giving error
Copilot said
Ajay, the error is happening because the way you’re trying to access the feature name from TestSourceParsed doesn’t match the actual API. In Cucumber’s plugin event model, TestSourceParsed gives you a GherkinDocument object, not a Node.Feature.

Here’s the correct way to implement it:

✅ Fixed handleTestSourceParsed
java


Copy
private void handleTestSourceParsed(TestSourceParsed event) {
// The parsed Gherkin document
io.cucumber.messages.types.GherkinDocument document = event.getSource();

    if (document != null && document.getFeature() != null) {
        String featureName = document.getFeature().getName();
        TestContext.getInstance().setFeatureName(featureName);
        System.out.println("Parsed Feature: " + featureName);
    }
}
🔎 Why This Works
event.getSource() returns the GherkinDocument (the AST of your .feature file).

From that, you call .getFeature() to get the Feature object.

.getName() gives you the actual feature name string.

Store it in TestContext so you can use it later in reports or logs.

📊 Best Practice
Instead of System.setProperty("fw.featureName", ...), always use:

java


Copy
TestContext.getInstance().setFeatureName(featureName);
Then anywhere in your framework:

java


Copy
String featureName = TestContext.getInstance().getFeatureName();
👉 If you’re still seeing errors, it’s likely a version mismatch (older Cucumber vs newer plugin API). I can show you both Cucumber v5+ (io.cucumber.plugin.event) and older v4 (cucumber.api.event) implementations side by side, so you can pick the one that matches your project. Would you like me to prepare that comparison?







Edit in a page
You said

/** Capture feature name when source is parsed */
private void handleTestSourceParsed(TestSourceParsed event) {
Feature feature = event.getNodes().stream().filter();
if (feature != null) {
TestContext.getInstance().setFeatureName(feature.getName());
System.out.println("Parsed Feature: " + feature.getName());
}
}
Copilot said
Ajay, the way you’ve written it:

java


Copy
Feature feature = event.getNodes().stream().filter();
isn’t valid — event.getNodes() returns a list of AST nodes, not a Feature object directly. You need to cast or unwrap the GherkinDocument that Cucumber gives you.

Here’s the correct approach depending on your Cucumber version:

✅ For Cucumber v5+ (io.cucumber.plugin.event)
java


Copy
private void handleTestSourceParsed(TestSourceParsed event) {
io.cucumber.messages.types.GherkinDocument document = event.getSource();

    if (document != null && document.getFeature() != null) {
        String featureName = document.getFeature().getName();
        TestContext.getInstance().setFeatureName(featureName);
        System.out.println("Parsed Feature: " + featureName);
    }
}
✅ For Older Cucumber v4 (cucumber.api.event)
You need to use TestSourcesModelProxy to resolve the feature name from the URI:

java


Copy
private final TestSourcesModelProxy testSources = new TestSourcesModelProxy();

private void handleTestSourceParsed(TestSourceParsed event) {
testSources.addTestSourceReadEvent(event.getUri(), event);
String featureName = testSources.getFeature(event.getUri()).getName();

    TestContext.getInstance().setFeatureName(featureName);
    System.out.println("Parsed Feature: " + featureName);
}
📊 Why This Fixes Your Error
event.getNodes() is not the right entry point — it’s just a list of parsed nodes.

You need either the GherkinDocument (event.getSource()) in newer versions, or TestSourcesModelProxy in older versions.

Once you have the Feature object, .getName() works correctly.

👉 Quick tip: check your pom.xml for the Cucumber version. If you’re on io.cucumber.plugin.event.*, use the first snippet. If you’re still on cucumber.api.event.*, use the second snippet.

Would you like me to show you a full Formatter class that supports both versions gracefully, so you don’t have to worry about which one your project is using?







Edit in a page
Monday
You said

best way to run scenario for 1000 data set scenario outline or the way I am using
Copilot said
For 1,000 datasets, using a Scenario Outline with an Examples table is not the best approach — it will bloat your feature file and slow down execution. The recommended way is to keep the feature file concise and drive large datasets from external sources (JSON, CSV, Excel, or DB) while reusing the same scenario template.

🔑 Comparison: Scenario Outline vs External Data Source
Approach	Pros	Cons	Best Use Case
Scenario Outline (Examples table)	- Simple, built-in Cucumber feature
- Easy for small datasets (5–20 rows)
- Stakeholder-readable	- Feature file becomes huge with 1000 rows
- Hard to maintain
- Slows parsing and reporting	Small parameter sets, smoke/regression tests
  External Data Source (JSON/CSV/Excel/DB)	- Scales to thousands of datasets
- Keeps feature files clean
- Centralized data management
- Can reuse across scenarios	- Requires custom step definitions to load data
- Slightly more setup effort	Large-scale data-driven testing, performance validation
  Hybrid (Scenario Outline + External file)	- Feature file shows intent
- Data stored externally
- Balance readability + scalability	- Slightly more complex wiring	Mid-size datasets (50–200 rows)


📊 Why External Data Wins for 1000 Rows
Maintainability: Feature files remain readable (only scenario template, no clutter).

Performance: Cucumber doesn’t need to parse 1000 rows in Gherkin; data is loaded at runtime.

Flexibility: You can swap datasets (e.g., regression vs performance) without touching the feature file.

Reporting: Extent or Allure can show each dataset run as a child node under the scenario, avoiding duplicate scenario entries.

🔧 Example: External JSON Data
Feature file stays simple:

gherkin


Copy
Feature: Login validation

Scenario Outline: Login with multiple datasets
Given I am on the login page
When I enter "<username>" and "<password>"
Then I should see "<message>"

    Examples: 
      | username | password | message |
      | <loaded from JSON> |
Step definition loads data externally:

java


Copy
@When("I enter {string} and {string}")
public void enterCredentials(String username, String password) {
// Load from JSON/CSV instead of hardcoding
driver.findElement(By.id("username")).sendKeys(username);
driver.findElement(By.id("password")).sendKeys(password);
}
Or, bypass Examples entirely and iterate datasets in Java:

java


Copy
List<TestData> dataSets = JsonLoader.load("loginData.json");
for (TestData data : dataSets) {
runScenario(data);
}
⚠️ Risks & Trade-offs
Scenario Outline with 1000 rows: parsing overhead, unreadable feature files, brittle maintenance.

External data: requires extra coding, but pays off in scalability and clarity.

Reporting: ensure your formatter (Extent integration) logs dataset info as child nodes, so stakeholders see which dataset failed.

✅ Recommendation for you, Ajay: Since you’re building a QA training framework and want professional reporting, use external JSON/CSV datasets with a clean scenario template. Wire Extent to show each dataset run as a child node under the scenario. This way, you can handle 1000+ datasets efficiently without bloating your .feature files.

Would you like me to draft a ready-to-use boilerplate showing how to plug a JSON dataset loader into your Cucumber + Extent framework, so you can run 1000 iterations cleanly?







Edit in a page
You said

yes
Copilot said
Great — let’s wire this up properly for your framework.

When you need to run 1,000 datasets, the best practice is to keep your .feature files lean and drive the data externally (JSON, CSV, Excel, or DB). Scenario Outlines with 1,000 rows are technically possible, but they’ll make your feature unreadable, slow to parse, and hard to maintain.

🔑 Why External Data is Better
Performance: Cucumber doesn’t have to parse 1,000 rows in Gherkin.

Maintainability: Feature files stay clean and stakeholder‑friendly.

Flexibility: Swap datasets without touching the .feature file.

Reporting: Extent can show each dataset run as a child node under the scenario.

📊 Example Setup
Feature File (clean template)
gherkin


Copy
Feature: Login validation

Scenario: Login with multiple datasets
Given I am on the login page
When I enter credentials
Then I should see the dashboard
Step Definition (load external data)
java


Copy
@When("I enter credentials")
public void enterCredentials() {
List<TestData> dataSets = JsonLoader.load("loginData.json");
for (TestData data : dataSets) {
driver.findElement(By.id("username")).sendKeys(data.getUsername());
driver.findElement(By.id("password")).sendKeys(data.getPassword());
driver.findElement(By.id("login")).click();

        // Log dataset run in Extent
        ExtentTestManager.getTest().createNode("Dataset: " + data.getUsername())
                          .info("Executed login with " + data.getUsername());
    }
}
JSON Dataset (loginData.json)
json


Copy
[
{ "username": "user1", "password": "pass1" },
{ "username": "user2", "password": "pass2" },
...
{ "username": "user1000", "password": "pass1000" }
]
⚡ Hybrid Option
If you want stakeholders to see some data in the .feature file, you can keep a Scenario Outline with a few rows (smoke test), and load the full 1,000 datasets externally for regression/performance runs.

✅ Recommendation for you, Ajay: Use external JSON/CSV datasets with a clean scenario template. Wire Extent so each dataset run is logged as a child node under the scenario. That way, you can handle 1,000+ datasets efficiently without bloating your .feature files.

Would you like me to draft a ready‑to‑use JSON loader utility class for your framework, so you can plug in external datasets immediately and run those 1,000 iterations cleanly?







Edit in a page
You said

but this way it is treating single scenario meaning only 1 test passed
Copilot said
You’re absolutely right — if you just loop through 1,000 datasets inside a single scenario, Cucumber (and Extent) will treat it as one scenario/test that either passes or fails overall. That’s why you’re only seeing “1 test passed” even though 1,000 iterations ran.

🔑 Why This Happens
Cucumber’s execution model: each Scenario or Scenario Outline row is a test case.

If you bypass that and iterate datasets inside a step definition, Cucumber thinks it’s still one scenario.

Extent (or any reporter) will only log one test node unless you explicitly create child nodes for each dataset.

✅ Best Ways to Handle 1000 Datasets
Option 1: Scenario Outline (built-in)
gherkin


Copy
Scenario Outline: Login validation
Given I am on the login page
When I enter "<username>" and "<password>"
Then I should see "<message>"

Examples:
| username | password | message |
| user1    | pass1    | success |
| user2    | pass2    | success |
...
| user1000 | pass1000 | success |
Pros: Each dataset is a separate test case → Cucumber + Extent show 1000 tests.

Cons: Feature file becomes massive and hard to maintain.

Option 2: External Data + Child Nodes (Recommended)
Keep feature file clean, but log each dataset run as a child node in Extent:

java


Copy
List<TestData> dataSets = JsonLoader.load("loginData.json");
ExtentTest parent = ExtentManager.getInstance().createTest("Login validation");

for (TestData data : dataSets) {
ExtentTest child = parent.createNode("Dataset: " + data.getUsername());
try {
runLogin(data);
child.pass("Passed for " + data.getUsername());
} catch (Exception e) {
child.fail("Failed for " + data.getUsername()).fail(e);
}
}
Pros: Feature file stays small, datasets externalized, Extent shows 1 parent + 1000 child nodes.

Cons: From Cucumber’s perspective, it’s still 1 scenario (so “1 test passed”), but Extent shows all 1000 runs individually.

Option 3: Hybrid
Use Scenario Outline for a small smoke set (10–20 rows).

Use external JSON/CSV for large regression sets (1000 rows).

This balances readability and scalability.

📊 Recommendation for You
Since you want professional reporting and scalability, go with Option 2:

Keep .feature files clean.

Drive 1000 datasets externally.

Log each dataset run as a child node in Extent.

Stakeholders will see 1000 results in the report, even though Cucumber counts it as 1 scenario.

👉 Do you want me to draft a ready-to-use boilerplate that wires JSON dataset loading into your Cucumber + Extent framework, so each dataset appears as a child node in the report? That way you’ll get both scalability and visibility without bloating your feature files.







Edit in a page
You said

Examples:
| username | password | message |
| <loaded from JSON> |
Copilot said
Ajay, the line you wrote:

gherkin


Copy
Examples:
| username | password | message |
| <loaded from JSON> |
won’t work directly in Cucumber — the Examples table must contain literal values. You can’t inject JSON into the .feature file like that.

✅ How to Load JSON Data Properly
1. Keep the Feature File Clean
   gherkin


Copy
Feature: Login validation

Scenario Outline: Login with multiple datasets
Given I am on the login page
When I enter "<username>" and "<password>"
Then I should see "<message>"

    Examples:
      | username | password | message |
      | dummy    | dummy    | dummy   |
👉 The Examples block is just a placeholder — you’ll override it with external data.

2. Load JSON in a Custom DataProvider
   Use a hook or step definition to replace the Examples with JSON data:

java


Copy
@DataTableType
public TestData testData(Map<String, String> entry) {
return new TestData(entry.get("username"), entry.get("password"), entry.get("message"));
}

@Before
public void loadExternalData(Scenario scenario) {
List<TestData> dataSets = JsonLoader.load("loginData.json");
// Attach datasets to scenario context
TestContext.getInstance().setAttribute("datasets", dataSets);
}
3. Iterate Datasets in Step Definitions
   java


Copy
@When("I enter {string} and {string}")
public void enterCredentials(String username, String password) {
driver.findElement(By.id("username")).sendKeys(username);
driver.findElement(By.id("password")).sendKeys(password);
driver.findElement(By.id("login")).click();
}
And in your runner/formatter, loop through the datasets and feed them into the scenario.

4. Extent Reporting
   Instead of one “scenario passed,” log each dataset run as a child node:

java


Copy
List<TestData> dataSets = TestContext.getInstance().getAttribute("datasets");
ExtentTest parent = ExtentManager.getInstance().createTest("Login validation");

for (TestData data : dataSets) {
ExtentTest child = parent.createNode("Dataset: " + data.getUsername());
try {
runLogin(data);
child.pass("Passed for " + data.getUsername());
} catch (Exception e) {
child.fail("Failed for " + data.getUsername()).fail(e);
}
}
📊 Bottom Line
Scenario Outline with 1000 rows → Cucumber counts 1000 tests, but feature file is huge.

External JSON loader → Feature file stays clean, Extent shows 1000 child nodes under one scenario.

If you want both Cucumber and Extent to count 1000 tests, you must generate the Examples dynamically from JSON before execution (using a plugin or preprocessor).

👉 Do you want me to show you a ready-to-use JSON loader utility class that plugs into your framework and automatically expands the Examples table at runtime, so Cucumber itself sees 1000 scenarios instead of just one?







Edit in a page
You said

how can load data from external file under examples
Copilot said
Ajay, here’s the key point: Cucumber’s Examples block cannot directly load external files. It only accepts literal values. If you want to drive Examples from JSON/CSV/Excel, you need to pre‑process or generate the Examples dynamically before Cucumber runs.

🔑 Options to Load External Data into Examples
1. Pre‑Generate Feature Files (Most Common)
   Write a small utility that reads your JSON/CSV and generates a .feature file with an expanded Examples table.

Example: login.feature.template → script expands it into login.feature with 1000 rows.

Pros: Cucumber sees 1000 scenarios, Extent shows 1000 tests.

Cons: You need a build step to generate features before running.

2. Custom Cucumber Plugin
   Implement a plugin that intercepts TestSourceParsed and injects rows into the Examples table at runtime.

This is advanced, but possible: you parse the Gherkin AST, append rows from JSON, and hand it back to Cucumber.

Pros: Feature file stays clean, data injected automatically.

Cons: More complex to maintain.

3. Hybrid Approach
   Keep a small Examples table in the feature file (for readability).

Load large datasets externally in step definitions and log them as child nodes in Extent.

Pros: Clean feature files, scalable.

Cons: From Cucumber’s perspective, still “1 scenario” unless you generate rows.

📊 Recommendation
For 1000 datasets, the most practical way is Option 1: Pre‑generate feature files.

Your .feature file stays human‑readable (template).

A script expands it with data before execution.

Cucumber + Extent both show 1000 scenarios/tests.

🔧 Example: Pre‑Generation Script (Java)
java


Copy
public class FeatureGenerator {
public static void main(String[] args) throws Exception {
List<TestData> dataSets = JsonLoader.load("loginData.json");
StringBuilder sb = new StringBuilder();
sb.append("Feature: Login validation\n\n");
sb.append("Scenario Outline: Login with multiple datasets\n");
sb.append("  Given I am on the login page\n");
sb.append("  When I enter \"<username>\" and \"<password>\"\n");
sb.append("  Then I should see \"<message>\"\n\n");
sb.append("Examples:\n");
sb.append("  | username | password | message |\n");

        for (TestData data : dataSets) {
            sb.append("  | ").append(data.getUsername())
              .append(" | ").append(data.getPassword())
              .append(" | ").append(data.getMessage())
              .append(" |\n");
        }

        Files.write(Paths.get("target/generated-login.feature"), sb.toString().getBytes());
    }
}
Run this before your Cucumber tests → it generates a .feature file with 1000 rows.

👉 So the best way to load external data under Examples is:

Generate the Examples table dynamically from JSON/CSV before execution.

This way, Cucumber treats each dataset as a separate scenario, and your reports show 1000 tests.

Would you like me to draft a ready‑to‑use JSON loader utility for your framework that plugs into this generator, so you can immediately expand your Examples table from external files?







Edit in a page
You said

feature geenrator utils which takes feature file name only, then it read all line from feature file , read dataset from data file append and then write temp feature file store in target
Copilot said
Got it — you want a Feature Generator utility that takes a feature file name, reads its content, loads datasets from an external data file (JSON/CSV/etc.), appends them under the Examples: section, and writes out a temporary feature file into target/.

Here’s a clean implementation you can drop into your framework:

🔧 FeatureGenerator Utility
java


Copy
package utils;

import java.io.*;
import java.nio.file.*;
import java.util.List;

public class FeatureGenerator {

    public static void generateFeature(String featureFileName, String dataFilePath) throws IOException {
        // Read original feature file
        List<String> featureLines = Files.readAllLines(Paths.get(featureFileName));

        // Load datasets (example: JSON loader, you can replace with CSV/Excel)
        List<TestData> dataSets = JsonLoader.load(dataFilePath);

        // Build new feature content
        StringBuilder sb = new StringBuilder();
        for (String line : featureLines) {
            sb.append(line).append(System.lineSeparator());

            // When we hit "Examples:" line, append datasets
            if (line.trim().startsWith("Examples:")) {
                sb.append("  | username | password | message |").append(System.lineSeparator());
                for (TestData data : dataSets) {
                    sb.append("  | ")
                      .append(data.getUsername()).append(" | ")
                      .append(data.getPassword()).append(" | ")
                      .append(data.getMessage()).append(" |")
                      .append(System.lineSeparator());
                }
            }
        }

        // Write to temp feature file in target/
        Path targetPath = Paths.get("target/generated-" + Paths.get(featureFileName).getFileName());
        Files.write(targetPath, sb.toString().getBytes());

        System.out.println("Generated feature file: " + targetPath.toAbsolutePath());
    }
}
🔧 Example JSON Loader
java


Copy
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.List;

public class JsonLoader {
public static List<TestData> load(String filePath) throws IOException {
ObjectMapper mapper = new ObjectMapper();
return mapper.readValue(new File(filePath), new TypeReference<List<TestData>>() {});
}
}
🔧 TestData Model
java


Copy
public class TestData {
private String username;
private String password;
private String message;

    // Getters & setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
📊 How It Works
Reads your .feature file line by line.

Detects the Examples: section.

Appends rows from external dataset file.

Writes a new .feature file into target/ (e.g., target/generated-login.feature).

Run Cucumber against the generated file → each dataset becomes a separate scenario.

👉 This way, you keep your original feature file clean, but at runtime you get a fully expanded feature with 1000 rows under Examples.

Would you like me to also show you how to hook this generator into your Maven/Gradle build so the expanded feature file is automatically created before Cucumber runs?







Edit in a page
You said

best way to call this generator before running test scenario
Copilot said
Ajay, the cleanest way to call your FeatureGenerator before running scenarios is to hook it into your test lifecycle — either at build time (Maven/Gradle) or at runtime (JUnit/TestNG hooks). That way, the expanded feature file is ready in target/ before Cucumber starts parsing.

🔑 Best Options
1. Maven Pre‑Execution (Recommended)
   Add a pre-integration-test phase goal in your pom.xml that runs the generator before Cucumber:

xml


Copy
<plugin>
<groupId>org.codehaus.mojo</groupId>
<artifactId>exec-maven-plugin</artifactId>
<version>3.1.0</version>
<executions>
<execution>
<id>generate-features</id>
<phase>pre-integration-test</phase>
<goals>
<goal>java</goal>
</goals>
<configuration>
<mainClass>utils.FeatureGenerator</mainClass>
<arguments>
<argument>src/test/resources/features/login.feature</argument>
<argument>src/test/resources/data/loginData.json</argument>
</arguments>
</configuration>
</execution>
</executions>
</plugin>
👉 This ensures the generator runs before Cucumber, producing target/generated-login.feature.

2. JUnit/TestNG @BeforeAll Hook
   If you prefer runtime generation:

java


Copy
@BeforeAll
public static void generateFeatures() throws IOException {
FeatureGenerator.generateFeature(
"src/test/resources/features/login.feature",
"src/test/resources/data/loginData.json"
);
}
Then configure your runner to point to target/generated-login.feature.

3. Gradle Task
   For Gradle users:

groovy


Copy
task generateFeatures(type: JavaExec) {
mainClass = 'utils.FeatureGenerator'
classpath = sourceSets.test.runtimeClasspath
args = ['src/test/resources/features/login.feature',
'src/test/resources/data/loginData.json']
}

test.dependsOn generateFeatures
📊 Recommendation for You
Since you’re building a QA training framework, the most professional approach is Option 1 (Maven pre‑integration). It keeps your build pipeline clean:

Original .feature files stay readable.

Expanded .feature files are generated automatically into target/.

Cucumber runs against the generated files, so you get 1000 scenarios counted individually in reports.

👉 Do you want me to show you how to configure your Cucumber runner so it automatically picks up the generated feature files from target/ instead of the originals? That way you don’t have to manually switch paths.







Edit in a page
Yesterday
You said

local file path to url java selenium
Copilot said
To open a local file path in Selenium you need to convert the file path into a proper file:// URL. Selenium’s driver.get() expects a URL, not a raw filesystem path.

✅ Example: Local File Path to URL in Java
java


Copy
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;

public class LocalFileTest {
public static void main(String[] args) {
WebDriver driver = new ChromeDriver();

        // Absolute path to your local HTML file
        File file = new File("C:/Users/Ajay/Desktop/testpage.html");

        // Convert to URL format
        String fileUrl = file.toURI().toString();

        // Open in browser
        driver.get(fileUrl);

        System.out.println("Opened local file: " + fileUrl);
    }
}
🔎 Key Points
Use File.toURI().toString() → this automatically converts C:\path\file.html into file:///C:/path/file.html.

Always use absolute paths (relative paths may fail depending on working directory).

Works with any browser driver (Chrome, Edge, Firefox).

⚡ Example Output
If your file is at C:\Users\Ajay\Desktop\testpage.html, the URL becomes:

Code


Copy
file:///C:/Users/Ajay/Desktop/testpage.html
👉 This way, Selenium treats your local file just like a hosted webpage. Would you like me to also show you how to serve local files via a lightweight HTTP server (like Jetty or Python’s http.server) so you can test them with http://localhost/... instead of file://? This is often more realistic for web automation.








Edit in a page


Message Copilot
Message Copilot




