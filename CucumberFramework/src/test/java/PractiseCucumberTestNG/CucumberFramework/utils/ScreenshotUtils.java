package PractiseCucumberTestNG.CucumberFramework.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    public static String takeScreenshot(WebDriver driver, String scenarioName) {
        String dateFolder = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        String timestamp = new SimpleDateFormat("HHmmss").format(new Date());
        String safeScenarioName = scenarioName.replaceAll("[^a-zA-Z0-9]", "").substring(0, Math.min(10, scenarioName.length()));

        String screenshotDir = "Screenshot/" + dateFolder;
        new File(screenshotDir).mkdirs();

        String screenshotPath = screenshotDir + "/" + timestamp + "_" + safeScenarioName + ".png";
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File(screenshotPath);

        try {
            org.apache.commons.io.FileUtils.copyFile(srcFile, destFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return screenshotPath;
    }
}
