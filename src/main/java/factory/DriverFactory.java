package factory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory
{

    public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    //Initialize the driver
    public void initDriver(String browser) 
    {
    	WebDriver driver = null;
    	 if(browser.equalsIgnoreCase("chrome")) 
    	 {
    		 ChromeOptions options = new ChromeOptions();
    		// ── Fix 1: Accept insecure/self-signed certificates ──
    		 options.addArguments("--disable-notifications");
    		 options.setAcceptInsecureCerts(true);             
             
            // ── Fix 2: Ignore SSL errors ──
             options.addArguments("--ignore-certificate-errors");
             options.addArguments("--ignore-ssl-errors");
             options.addArguments("--allow-insecure-localhost");
             options.addArguments("--disable-web-security");

             // ── Fix 3: Bypass security warnings ──
             options.addArguments("--allow-running-insecure-content");
             options.addArguments("--reduce-security-for-testing");
             driver = new ChromeDriver(options);

         }
    	 else if(browser.equalsIgnoreCase("firefox")) 
    	 {
    		 FirefoxOptions options = new FirefoxOptions();   		 
    		// ── Fix 1: Accept insecure certificates ──
             options.setAcceptInsecureCerts(true);

             // ── Fix 2: Set security preferences ──
             options.addPreference("network.stricttransportsecurity"+".preloadlist", false);
             options.addPreference("security.cert_pinning.enforcement_level", 0);
             options.addPreference("network.security.esni.enabled", false);           
             options.addPreference("dom.webnotifications.enabled", false);

         

             driver = new FirefoxDriver(options);

         }
    	 else if(browser.equalsIgnoreCase("edge")) 
    	 {
    		 EdgeOptions options=new EdgeOptions();
    		 // ── Fix 1: Accept insecure certificates ──
             options.setAcceptInsecureCerts(true);

             // ── Fix 2: Ignore SSL errors ──
             options.addArguments("--ignore-certificate-errors");
             options.addArguments("--ignore-ssl-errors");
             options.addArguments("--allow-insecure-localhost");
             options.addArguments("--disable-notifications");
             driver = new EdgeDriver(options);

         }
    	 else
    	 {
    		 throw new RuntimeException("Invalid browser name: " + browser);
    	 }
    	 
    	 //Store in ThreadLocal-Associates driver with current thread
    	 tlDriver.set(driver);

    	 WebDriver driverInstance = getDriver();
    	 
    	 if (driverInstance == null) 
    	 {
    	     throw new RuntimeException("Driver initialization failed!");
    	 }
    	 
    	 driverInstance.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 driverInstance.manage().window().maximize();

    	 System.out.println("Thread ID: " + Thread.currentThread().getId());
    	 System.out.println("Driver initialized: " + driverInstance);

         
    }
    
    //Get Driver
    public static WebDriver getDriver()
    {     
    	return tlDriver.get();  	
    }
    
    //Quit Driver (IMPORTANT for parallel execution)
    public static void quitDriver() 
    {
        if (tlDriver.get() != null) 
        {
            tlDriver.get().quit();
            tlDriver.remove(); // prevents memory leak
        }
    }
}

