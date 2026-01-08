package com.java.automation.utils;

import com.java.automation.base.BaseTest;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    // Automatically call on failure
    @Override
    public void onTestFailure(ITestResult result) {
        // Get an instance of the current test class and obtain the driver.
        Object testClass = result.getInstance();
        WebDriver driver = ((BaseTest) testClass).getDriver();

        if (driver != null) {
            saveScreenshot(driver);
        }else {
            System.out.println("======= error：Driver is null=======");
        }
    }

    // Upload the screenshot as an attachment to Allure.
    @Attachment(value = "Screenshot of failure", type = "image/png")
    public byte[] saveScreenshot(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}
