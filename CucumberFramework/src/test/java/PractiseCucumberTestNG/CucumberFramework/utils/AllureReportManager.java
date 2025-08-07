package PractiseCucumberTestNG.CucumberFramework.utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;

public class AllureReportManager {

    public static void attachScreenshotToAllure(WebDriver driver, String stepName) {
        try {
            byte[] screenshotBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(stepName, new ByteArrayInputStream(screenshotBytes));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
