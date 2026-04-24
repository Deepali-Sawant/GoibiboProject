package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setUp() {
        System.out.println("Launching browser...");
        DriverFactory df;
        df=new DriverFactory();
        df.initDriver("firefox");
        DriverFactory.getDriver().get("https://www.goibibo.com/");
    }

    @After
    public void tearDown() {
        System.out.println("Closing browser...");
        DriverFactory.quitDriver();
    }
}