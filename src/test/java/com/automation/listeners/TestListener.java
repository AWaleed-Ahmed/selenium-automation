package com.automation.listeners;

import com.automation.utils.DriverManager;
import com.automation.utils.ScreenshotUtil;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Path;

/** Takes a screenshot whenever a test fails. Runs before @AfterMethod, so the browser is still open. */
public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        Path file = ScreenshotUtil.capture(DriverManager.getDriver(), result.getName());
        if (file != null) System.out.println("Screenshot saved: " + file.toAbsolutePath());
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("START: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("PASS : " + result.getName());
    }
}
