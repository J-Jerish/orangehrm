package com.jerish.tests;

import com.jerish.core.Config;
import com.jerish.core.DriverFactory;
import com.jerish.core.ScreenshotUtil;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        driver = DriverFactory.create();

        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(Config.getInt("implicitWaitSec"))
        );

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(Config.getInt("explicitWaitSec"))
        );

        driver.get(Config.get("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtil.takeScreenshot(driver, result.getName());
        }

        if (driver != null) {
            driver.quit();
        }
    }
}