package PractiseCucumberTestNG.CucumberFramework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import PractiseCucumberTestNG.CucumberFramework.utils.BrowserUtils;

public class LoginPage {

    private WebDriver driver;

    // Locators
    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("submit");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void enterUsername(String username) {
        BrowserUtils.sendKeys(usernameField, username, driver);
    }

    public void enterPassword(String password) {
        BrowserUtils.sendKeys(passwordField, password, driver);
    }

    public void clickLogin() {
        BrowserUtils.click(loginButton, driver);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // Optional: Verify success/failure
    public boolean isLoginButtonDisplayed() {
        return BrowserUtils.isElementDisplayed(loginButton, driver);
    }
}
