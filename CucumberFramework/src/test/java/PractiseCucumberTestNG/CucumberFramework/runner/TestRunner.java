package PractiseCucumberTestNG.CucumberFramework.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/feature",         // Path to feature file(s)
    glue = {"PractiseCucumberTestNG/CucumberFramework/stepdefinitions", "PractiseCucumberTestNG/CucumberFramework/hooks"},                         // Step definitions package
    plugin = {
        "pretty",
        "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/Cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"  // For ExtentReport
    },
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}