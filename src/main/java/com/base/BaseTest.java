package com.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.utils.ConfigReader;
import com.utils.ExtentManager;
import com.utils.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import java.lang.reflect.Method;

public class BaseTest {
    protected WebDriver driver;
    protected static ExtentReports extent;
    protected static ExtentTest test;

    @BeforeSuite
    public void setupReport() {
        extent = ExtentManager.getInstance();
    }
    
    @BeforeMethod
    public void setUp(Method method) {
        // 1. Initialize the Extent Test logger using the method name
        test = extent.createTest(method.getName());

        // 2. Read 'browser' and site URL dynamically from config file properties
        String browserName = ConfigReader.getProperty("browser");
        String appUrl = ConfigReader.getProperty("url");

        // 3. Open the browser exactly ONCE and maximize it
        driver = WebDriverFactory.createDriver(browserName);
        
        // 4. Navigate to the application URL
        driver.get(appUrl);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // Track test results and log them to the Extent HTML report
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail("Test Case FAILED: " + result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Case PASSED successfully.");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test Case SKIPPED.");
        }

        // Clean up and close the active browser window instance cleanly
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void flushReport() {
        // Writes everything to the Extent HTML report file
        if (extent != null) {
            extent.flush();
        }
    }
}