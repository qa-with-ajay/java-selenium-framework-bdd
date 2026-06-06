package pages;

import framework.base.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By username = By.name("username");

    private final By password = By.name("password");

    private final By loginButton = By.id("loginBtn");

    public void login(String user, String pass) {
        type(username, user);
        type(password, pass);
        click(loginButton);

    }
}