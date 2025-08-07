package PractiseCucumberTestNG.CucumberFramework.base;

import org.openqa.selenium.WebDriver;
import PractiseCucumberTestNG.CucumberFramework.utils.DriverManager;

public class BaseClass {
    public static WebDriver driver;

    public static void initializeDriver() {
        driver = DriverManager.getDriver(); // Centralized creation
    }

    public static void quitDriver() {
        DriverManager.quitDriver(); // Centralized destruction
    }
}
