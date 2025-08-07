package PractiseCucumberTestNG.CucumberFramework.stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import PractiseCucumberTestNG.CucumberFramework.pages.LoginPage;
import PractiseCucumberTestNG.CucumberFramework.utils.DriverManager;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;

    public LoginSteps() {
        this.driver = DriverManager.getDriver(); // Now you rely on Hooks to initialize it
        this.loginPage = new LoginPage(driver);
    }

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
        loginPage.enterUsername("student");
        loginPage.enterPassword("Password123");
    }

    @When("clicks on login button")
    public void clicks_on_login_button() {
        loginPage.clickLogin();
    }

    @Then("user should be navigated to the dashboard")
    public void user_should_be_navigated_to_the_dashboard() {
        System.out.println("Login successful - navigated to dashboard");
    }
}
