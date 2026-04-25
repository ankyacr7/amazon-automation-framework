package com.amazon.basetest;

import java.lang.reflect.Method;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.amazon.base.BasePage;
import com.amazon.pages.BusinessPage;
import com.amazon.pages.HomePage;
import com.amazon.pages.RegistrationPage;
import com.amazon.pages.SigninPage;
import com.amazon.reports.ExtentReportManager;
import com.amazon.testdatasreaders.ExcelReader;
import com.amazon.utils.ConfigReader;
import com.aventstack.extentreports.Status;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Basetest {

    private static final Logger logger = LogManager.getLogger(Basetest.class);

    public WebDriver driver;
    protected BasePage basePage;
    public RegistrationPage registrationPage;
    public SigninPage signInPage;
    public HomePage homePage;
    public BusinessPage businessPage;
    public ConfigReader configReader;
    public ExcelReader excelReader;

    private static int totalTests = 0;
    private static int passedTests = 0;
    private static int failedTests = 0;
    private static int skippedTests = 0;

    public WebDriver getLocalDriver() {
        return LocalDriver.get();
    }

    @BeforeSuite(alwaysRun = true)
    public void setupSuite() {
        ExtentReportManager.initReports();   // ✅ report init
        ExtentReportManager.getReport().setSystemInfo("Suite Name", "Amazon Suite");
    }

    @BeforeTest(alwaysRun = true)
    public void setupTest(ITestContext context) {
        String testName = context.getName();
        logger.info("Starting Execution for Test => " + testName);
        ExtentReportManager.getReport().setSystemInfo("Test Name", testName);
    }

    @BeforeMethod(alwaysRun = true)
    public void baseSetup(Method method) {
        ExtentReportManager.createTest(method.getName());

        configReader = new ConfigReader();

        // ✅ driver initialize आधी कर
        driver = new BasePage().initDriver(configReader.getBrowser());
        LocalDriver.set(driver);
        driver.get(configReader.getUrl());

        // ✅ driver तयार झाल्यावर page objects तयार कर
        basePage = new BasePage(driver);
        registrationPage = new RegistrationPage(driver);
        signInPage = new SigninPage(driver);
        homePage = new HomePage(driver);
        businessPage = new BusinessPage(driver);
    }



    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) {
        totalTests++;
        if (ExtentReportManager.getTest() != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                ExtentReportManager.getTest().fail(result.getThrowable());
                failedTests++;
            } else if (result.getStatus() == ITestResult.SKIP) {
                ExtentReportManager.getTest().skip(result.getThrowable());
                skippedTests++;
            } else {
                ExtentReportManager.getTest().pass("Test passed");
                passedTests++;
            }
            ExtentReportManager.getTest().log(Status.INFO, "Test Method Execution completed");
        }

        if (getLocalDriver() != null) {
            getLocalDriver().quit();
            LocalDriver.remove();
        }
        logger.info("Closing Browser - " + configReader.getBrowser());
    }

    @AfterSuite(alwaysRun = true)
    public void generateReport() {
        int executedTests = totalTests - skippedTests;
        double passPercentage = executedTests > 0 ? ((double) passedTests / executedTests) * 100 : 0.0;

        ExtentReportManager.createCustomTable(
                String.valueOf(executedTests),
                String.valueOf(passedTests),
                String.valueOf(failedTests),
                String.valueOf(skippedTests),
                String.format("%.2f", passPercentage),
                configReader.getBrowser(),
                configReader.getUrl()
        );

        ExtentReportManager.flushReports();
    }
    
}
