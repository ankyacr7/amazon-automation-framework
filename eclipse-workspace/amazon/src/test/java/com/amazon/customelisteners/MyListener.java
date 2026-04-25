package com.amazon.customelisteners;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.IAnnotationTransformer;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import com.amazon.basetest.Basetest;
import com.amazon.reports.ExtentReportManager;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MyListener extends Basetest implements ITestListener, IAnnotationTransformer {

    private static final Logger logger = LogManager.getLogger(MyListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        String className = result.getTestClass().getName()
                .substring(result.getTestClass().getName().lastIndexOf('.') + 1);
        String methodName = result.getMethod().getMethodName();
        logger.info("Started Test: " + className + " => " + methodName);

        // ✅ Simplified createTest call
        ExtentReportManager.createTest(className + "." + methodName);
        ExtentReportManager.getTest().log(Status.INFO, "Test Started: " + className + " => " + methodName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String className = result.getTestClass().getName()
                .substring(result.getTestClass().getName().lastIndexOf('.') + 1);
        String methodName = result.getMethod().getMethodName();

        ExtentReportManager.getTest().log(Status.PASS,
                "Test Successful: " + className + " => " + methodName);
        logger.info("Test Successful: " + className + " => " + methodName);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String className = result.getTestClass().getName()
                .substring(result.getTestClass().getName().lastIndexOf('.') + 1);
        String methodName = result.getMethod().getMethodName();

        ExtentReportManager.getTest().log(Status.SKIP,
                "Test Skipped: " + className + " => " + methodName);
        logger.info("Test Skipped: " + className + " => " + methodName);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String className = result.getTestClass().getName()
                .substring(result.getTestClass().getName().lastIndexOf('.') + 1);
        String methodName = result.getMethod().getMethodName();

        ExtentReportManager.getTest().log(Status.FAIL,
                "Test Failed: " + className + " => " + methodName);
        ExtentReportManager.getTest().log(Status.FAIL, result.getThrowable());

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String dynamicScreenshotName = result.getName() + "_" + formatter.format(now);

        File fIn = ((TakesScreenshot) getLocalDriver()).getScreenshotAs(OutputType.FILE);
        try {
            String screenshotDir = System.getProperty("user.dir") + "/src/test/resources/Screenshots/";
            File screenshotFolder = new File(screenshotDir);
            if (!screenshotFolder.exists()) {
                screenshotFolder.mkdirs();
            }

            String screenshotPath = screenshotDir + dynamicScreenshotName + ".png";
            File destinationFile = new File(screenshotPath);

            FileUtils.copyFile(fIn, destinationFile);

            ExtentReportManager.getTest().fail("Screenshot for Failure",
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
        } catch (IOException io) {
            io.printStackTrace();
            logger.error(io.getMessage());
        }
    }

    @Override
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        annotation.setRetryAnalyzer(MyRetryAnalyzer.class);
    }
}
