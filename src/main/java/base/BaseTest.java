package base;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import factory.DriverFactory;
import org.testng.ITestResult;
import utils.ScreenshotUtils;

public class BaseTest
{

    public WebDriver driver;
    public Properties prop;
    public DriverFactory df;

    @BeforeMethod
    public void setup() throws Exception 
    {
    	
        prop = new Properties();
        FileInputStream ip = new FileInputStream("src/main/resources/config.properties");

        prop.load(ip);
        String browser = prop.getProperty("browser");
        //prop → an object of Properties class (java.util.Properties)
        //getProperty("browser") → fetches the value of key "browser"
        //"browser" → key in your .properties file
        //browsername → variable storing that value
        System.out.println("Launching browser: " + browser);

         df = new DriverFactory();
        //initialize + fetch from ThreadLocal
        df.initDriver(browser);
        driver = DriverFactory.getDriver();      
      

        if(driver==null) 
        {
            throw new RuntimeException("Driver not initialized!");
        }
        
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        String urlname = prop.getProperty("url");
        driver.get(urlname); 
        System.out.println("Navigated to: " + urlname);
        //driver.get(prop.getProperty("url"));  
        
        
    }

    @AfterMethod
    public void tearDown(ITestResult result)
    {
       /*If test fails:
		Capture screenshot
		Save with test name*/
        if (result.getStatus() == ITestResult.FAILURE) 
        {
            ScreenshotUtils.takeScreenshot(driver, result.getName());
        }

        if (driver != null)
        {
            driver.quit();
        }
    }

	
}


