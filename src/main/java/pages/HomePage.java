package pages;

import org.openqa.selenium.WebDriver;
import locators.HomePageLocators;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver)
    {

        this.driver = driver;

    }

    public void launchWebsite()
    {

        driver.get("https://www.goibibo.com");

    }

    public String getPageTitle()
    {

        return driver.getTitle();

    }

}