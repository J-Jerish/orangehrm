package com.jerish.core;

import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static void takeScreenshot(WebDriver driver, String testName) {

        try {
            String timestamp =
                    new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            String path = "screenshots/" + testName + "_" + timestamp + ".png";
            
            FileUtils.copyFile(src, new File(path));

            System.out.println("Screenshot saved: " + path);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
