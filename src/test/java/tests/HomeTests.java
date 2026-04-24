package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;

public class HomeTests extends BaseTest {

    @Test(enabled=false)
    public void verifyHomePageLaunch()
    {

        HomePage home = new HomePage(driver);

        home.launchWebsite();

        String title = home.getPageTitle();

        System.out.println("Page Title: " + title);

        Assert.assertTrue(title.contains("Goibibo"));

    }

}