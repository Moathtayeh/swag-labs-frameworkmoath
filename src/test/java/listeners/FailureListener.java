package listeners;
import base.BaseTest;

import io.qameta.allure.Allure;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

public class FailureListener  implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        Object testInstance = result.getInstance();

        if (testInstance instanceof BaseTest) {

            BaseTest baseTest = (BaseTest) testInstance;

            WebDriver driver = baseTest.getDriver();

            if (driver != null) {
                try {
                    byte[] screenshot =
                            ((TakesScreenshot) driver)
                                    .getScreenshotAs(OutputType.BYTES);

                    Allure.addAttachment(
                            "Failure Screenshot",
                            "image/png",
                            new ByteArrayInputStream(screenshot),
                            ".png"
                    );

                } catch (Exception e) {
                    System.out.println(
                            "Could not capture screenshot: " + e.getMessage()
                    );
                }
            }
        }

        System.out.println("FAILED TEST: " + result.getName());
        System.out.println("FAILURE REASON: " + result.getThrowable());
    }
}


