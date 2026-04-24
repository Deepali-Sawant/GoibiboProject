package utils;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseTest;
import locators.FlightsPageLocators;

public class PopupUtils extends BaseTest
{

    public static void closeLoginPopup(RemoteWebDriver driver) 
    {

        try {

            driver.findElement(FlightsPageLocators.Initialpopup).click();

        } catch (Exception e) {

            System.out.println("Popup not present");

        }

    }
    
    public static void AlertPopup(RemoteWebDriver driver) 
    {

    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	wait.until(ExpectedConditions.alertIsPresent());

    	Alert alert = driver.switchTo().alert();

    	alert.dismiss();

    }

}