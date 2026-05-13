package utils;



import org.testng.*;
import org.openqa.selenium.WebDriver;

import base.BaseTest;
import com.aventstack.extentreports.MediaEntityBuilder;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        BaseTest base = (BaseTest) result.getInstance();
        WebDriver driver = base.driver;

        String path = ScreenshotUtil.capture(
                driver,
                result.getMethod().getMethodName()
        );

        base.test.fail("Test Failed",
                MediaEntityBuilder
                        .createScreenCaptureFromPath(path)
                        .build());
    }
}

