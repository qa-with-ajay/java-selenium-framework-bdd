package steps;

import framework.base.BaseSteps;
import framework.context.TestContext;

import framework.reporting.ExtentReportLogger;
import framework.utils.DataLoader;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.TestData;
import io.cucumber.java.en.Given;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import pages.LoginPage;

import java.util.List;
import java.util.Map;

public class LoginSteps extends BaseSteps {

    private final LoginPage loginPage = new LoginPage();
    private static final Logger logger = LogManager.getLogger(LoginSteps.class.getName());

    @Given("user loads dataset at index {int}")
    public void loadDataset(int index) {
        List<TestData> dataSets = DataLoader.loadData("src/test/resources/testdata/TestData.xlsx", "dataset", TestData.class);
        TestData data = dataSets.get(index - 1);
        logger.info("Username: " + data.getUsername());
        logger.info("Password: " + data.getPassword());
        TestContext.getInstance().set("TestData", data);
        ExtentReportLogger.pass("data reading");
    }

    @Given("user print data from data driven using data injection")
    public void printDataDataProvider() {
        TestData data = TestContext.getInstance().get("dataset", TestData.class);
        logger.info("Username: " + data.getUsername());
        logger.info("Password: " + data.getPassword());
        ExtentReportLogger.pass("Test passed");
    }

    @Given("user print data from data driven using scenario outline for {int}")
    public void printDataScenarioOutline(Integer index) {
        List<TestData> dataSets = DataLoader.loadData("TestData.json", "dataset", TestData.class);
        TestContext.getInstance().set("dataset", dataSets.get(index));
        TestData data = TestContext.getInstance().get("dataset", TestData.class);
        logger.info("Username: " + data.getUsername());
        logger.info("Password: " + data.getPassword());
        ExtentReportLogger.pass("Test passed");
    }

    @Given("user print data from data json data file")
    public void printData(){
        Map<String, Object> map = (Map<String, Object>) TestContext.getInstance().get("dataset");
        logger.info(map.get("username"));
    }

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        getDriver().get("https://rahulshettyacademy.com/client/#/auth/login");
    }

    @When("I enter valid username and password")
    public void i_enter_valid_username_and_password() {
        getDriver().findElement(By.id("userEmail")).sendKeys("validuser@example.com");
        getDriver().findElement(By.id("userPassword")).sendKeys("ValidPassword123");
    }

    @When("I enter invalid username and password")
    public void i_enter_invalid_username_and_password() {
        getDriver().findElement(By.id("userEmail")).sendKeys("invalid@example.com");
        getDriver().findElement(By.id("userPassword")).sendKeys("WrongPassword");
    }

    @When("I leave username and password fields empty")
    public void i_leave_username_and_password_fields_empty() {
        getDriver().findElement(By.id("userEmail")).clear();
        getDriver().findElement(By.id("userPassword")).clear();
    }

    @And("I click on the login button")
    public void i_click_on_the_login_button() {
        getDriver().findElement(By.id("login")).click();
    }

    @Then("I should be redirected to the dashboard")
    public void i_should_be_redirected_to_the_dashboard() {
        assertTrue(getDriver().getCurrentUrl().contains("dashboard"));
        getDriver().quit();
    }

    @Then("I should see an error message")
    public void i_should_see_an_error_message() {
        String errorMsg = getDriver().findElement(By.cssSelector(".toast-message")).getText();
        assertTrue(errorMsg.contains("Incorrect"));
        getDriver().quit();
    }

    @Then("I should see a validation message")
    public void i_should_see_a_validation_message() {
        String validationMsg = getDriver().findElement(By.cssSelector(".invalid-feedback")).getText();
        assertTrue(validationMsg.length() > 0);
        getDriver().quit();
    }
}