package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtils {

    public static void takeScreenshot(WebDriver driver, String testName) {

        try {
            String timeStamp = new SimpleDateFormat("ddMMyyyy_HHmmss").format(new Date());

            File src;

            //Full page screenshot only for Firefox
            if (driver instanceof FirefoxDriver) {
                src = ((FirefoxDriver) driver).getFullPageScreenshotAs(OutputType.FILE);
            } 
            else {
                // Works for Chrome, Edge, etc.
                src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            }

            // Ensure folder exists
            File folder = new File("./Screenshots/");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            File dest = new File("./Screenshots/" + testName + "_" + timeStamp + ".png");

            FileUtils.copyFile(src, dest);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}