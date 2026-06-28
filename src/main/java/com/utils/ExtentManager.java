package com.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            // Set the location where the report HTML will be generated
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter("test-output/ExtentReport.html");
            
            // Custom Configuration
            sparkReporter.config().setReportName("BrowswerStack Automation Results");
            sparkReporter.config().setDocumentTitle("BrowserStack Test Execution Report");
            sparkReporter.config().setTheme(Theme.DARK); // Use DARK or STANDARD theme

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            
            // System Environment Details
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Tester", "Dilshad");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
        }
        return extent;
    }
}