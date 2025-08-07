package PractiseCucumberTestNG.CucumberFramework.hooks;

import PractiseCucumberTestNG.CucumberFramework.utils.ExtentReportManager;
import PractiseCucumberTestNG.CucumberFramework.utils.AllureReportManager;
import PractiseCucumberTestNG.CucumberFramework.utils.DriverManager;
import PractiseCucumberTestNG.CucumberFramework.utils.ScreenshotUtils;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.*;

public class Hooks {

    private static ExtentReports extent;
    private static ExtentTest feature;
    private static ExtentTest scenarioTest;
    private static ExtentTest stepNode;

    @Before
    public void beforeScenario(Scenario scenario) {
        extent = ExtentReportManager.getReporter(scenario.getName());
        scenarioTest = extent.createTest(scenario.getName());
        DriverManager.getDriver();  // initialize driver
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
    	 WebDriver driver = DriverManager.getDriver();
    	String screenshotPath = ScreenshotUtils.takeScreenshot(DriverManager.getDriver(), scenario.getName());
        
        // Allure Screenshot
        AllureReportManager.attachScreenshotToAllure(driver, "Step Screenshot");

        // Extent Reporting
        
        if (scenario.isFailed()) {
            scenarioTest.fail("Step failed").addScreenCaptureFromPath(screenshotPath);
        } else {
            scenarioTest.pass("Step passed").addScreenCaptureFromPath(screenshotPath);
        }
    }

    @After
    public void afterScenario() {
        DriverManager.quitDriver();
        extent.flush();
    }
}
