package com.amazon.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    // Initialize report
    public static void initReports() {
        ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    public static ExtentReports getReport() {
        return extent;
    }

    // Create test entry
    public static void createTest(String testName) {
        if (extent == null) {
            initReports(); // safety check
        }
        ExtentTest extentTest = extent.createTest(testName);
        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    // Flush report
    public static void flushReports() {
        if (extent != null) {
            extent.flush();
        }
    }

    // Custom summary table
    public static void createCustomTable(String executed, String passed, String failed,
                                         String skipped, String passPercentage,
                                         String browser, String url) {
        if (extent != null) {
            ExtentTest summary = extent.createTest("Suite Summary");
            String table = "<table border='1' style='border-collapse:collapse;width:60%'>"
                    + "<tr style='background-color:#f2f2f2'>"
                    + "<th>Total Executed</th><th>Passed</th><th>Failed</th><th>Skipped</th>"
                    + "<th>Pass %</th><th>Browser</th><th>URL</th></tr>"
                    + "<tr>"
                    + "<td>" + executed + "</td>"
                    + "<td style='color:green'>" + passed + "</td>"
                    + "<td style='color:red'>" + failed + "</td>"
                    + "<td style='color:orange'>" + skipped + "</td>"
                    + "<td>" + passPercentage + "</td>"
                    + "<td>" + browser + "</td>"
                    + "<td>" + url + "</td>"
                    + "</tr></table>";
            summary.info(table);
        }
    }
}
