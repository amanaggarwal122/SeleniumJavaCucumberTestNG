package PractiseCucumberTestNG.CucumberFramework.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports getReporter(String scenarioName) {
        if (extent == null) {
            String dateFolder = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            String timestamp = new SimpleDateFormat("HHmmss").format(new Date());
            String safeName = scenarioName.replaceAll("[^a-zA-Z0-9]", "").substring(0, Math.min(15, scenarioName.length()));
            String reportPath = "ExtentReport/" + dateFolder;
            new File(reportPath).mkdirs();

            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath + "/" + timestamp + "_" + safeName + ".html");
            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }
}
