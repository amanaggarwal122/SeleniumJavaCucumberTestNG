package PractiseCucumberTestNG.CucumberFramework.utils;

import org.openqa.selenium.*;
import static PractiseCucumberTestNG.CucumberFramework.utils.WaitUtils.*;

public class BrowserUtils {

    private static final int DEFAULT_TIMEOUT = 10;

    public static void click(By locator, WebDriver driver) {
        waitForElementClickable(driver, locator, DEFAULT_TIMEOUT).click();
    }

    public static void sendKeys(By locator, String value, WebDriver driver) {
        WebElement element = waitForElementVisible(driver, locator, DEFAULT_TIMEOUT);
        element.clear();
        element.sendKeys(value);
    }

    public static String getText(By locator, WebDriver driver) {
        return waitForElementVisible(driver, locator, DEFAULT_TIMEOUT).getText();
    }

    public static boolean isElementDisplayed(By locator, WebDriver driver) {
        try {
            return waitForElementVisible(driver, locator, DEFAULT_TIMEOUT).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
