package com.parabank.listeners;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.parabank.utils.DriverFactory;
import com.parabank.utils.ExtentManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

public class TestListener implements ITestListener, ISuiteListener {

    @Override
    public void onStart(ISuite suite) {
        ExtentManager.getExtent(); // init
    }

    @Override
    public void onFinish(ISuite suite) {
        ExtentManager.flush();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentManager.setTest(ExtentManager.getExtent().createTest(result.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.getTest().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentManager.getTest().log(Status.FAIL, result.getThrowable());
        WebDriver driver = DriverFactory.getDriver();
        if (driver != null) {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String screenshotName = result.getMethod().getMethodName() + "_" + System.currentTimeMillis() + ".png";
            String dest = Paths.get("reports", screenshotName).toString();
            try {
                FileUtils.copyFile(src, new File(dest));
                ExtentManager.getTest().fail("Screenshot", MediaEntityBuilder.createScreenCaptureFromPath(dest).build());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override public void onTestSkipped(ITestResult result) { ExtentManager.getTest().log(Status.SKIP, "Skipped"); }
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) { }
    @Override public void onStart(ITestContext context) { }
    @Override public void onFinish(ITestContext context) { }
}
