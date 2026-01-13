package com.parabank.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.ExtentTest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ExtentManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> tlTest = new ThreadLocal<>();
    private static final String REPORT_DIR = "reports";
    private static final String REPORT_FILE = "reports/extent-report.html";

    public static synchronized ExtentReports getExtent() {
        if (extent == null) {
            try {
                Path reportDir = Paths.get(REPORT_DIR);
                if (!Files.exists(reportDir)) {
                    Files.createDirectories(reportDir);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

            extent = new ExtentReports();
            ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_FILE);
            spark.config().setDocumentTitle("ParaBank Automation Report");
            spark.config().setReportName("ParaBank Automation");
            spark.config().setTheme(Theme.STANDARD);
            extent.attachReporter(spark);

            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        }
        return extent;
    }

    public static synchronized void flush() {
        if (extent != null) {
            extent.flush();
        }
    }

    public static void setTest(ExtentTest test) {
        tlTest.set(test);
    }

    public static ExtentTest getTest() {
        return tlTest.get();
    }
}
