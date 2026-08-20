
package com.jerish.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class DriverFactory {

    public static WebDriver create() {
        String browser = Config.get("browser");
        boolean headless = Boolean.parseBoolean(Config.get("headless"));
        int implicit = Config.getInt("implicitWaitSec");

        WebDriver driver;

        switch (browser.toLowerCase()) {
            case "chrome":
            default:
                ChromeOptions options = new ChromeOptions();
                if (headless) options.addArguments("--headless=new");
                options.addArguments("--start-maximized");
                driver = new ChromeDriver(options); // Selenium Manager auto-handles driver
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicit));
        return driver;
    }
}
