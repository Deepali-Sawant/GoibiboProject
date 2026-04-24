package pages;

import java.lang.reflect.Array;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseTest;
import factory.DriverFactory;
import locators.FlightsPageLocators;
import utils.WaitUtil;

public class FlightsPage 
{
    
	/*WebDriver driver;
	static JavascriptExecutor js;
	public FlightsPage() 
	{
		driver = DriverFactory.getDriver();
	}*/
	/*WebDriver driver;
	static JavascriptExecutor js;

	 public FlightsPage(WebDriver driver) 
	 {
	        this.driver = driver;
	        //this.wait   = new WebDriverWait(driver, Duration.ofSeconds(30));
	 }

	public void InitialPopup() 
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.Initialpopup);
   	    driver.findElement(FlightsPageLocators.Initialpopup).click(); 					
	}

	public void InternationalSalePopup() 
	{	
		
		    if(driver.findElements(FlightsPageLocators.InternationalSale).size() > 0)
		    {
		        driver.findElement(FlightsPageLocators.InternationalSale).click();
		    }		
	}

	public void InternationalSalePopupClose() 
	{
		 if(driver.findElements(FlightsPageLocators.InternationalSaleClose).size() > 0)
		    {
		        driver.findElement(FlightsPageLocators.InternationalSaleClose).click();
		    }			
	}
	public void handleGoWorkPopup()
	{
	    if(driver.findElements(FlightsPageLocators.GoWorkPopup).size()>0)
	    {
	        driver.findElement(FlightsPageLocators.GoWorkPopup).click();
	    }
	}

	public void OutsideClick() 
	{  
		if(driver.findElements(FlightsPageLocators.OutsidePopup).size()>0)
        {
			driver.findElement(FlightsPageLocators.OutsidePopup).click();
        }	
		
	}
	public void clickoutsidePopup()
	{
		if(driver.findElements(FlightsPageLocators.clickoutsidePopup).size()>0)
        {
			driver.findElement(FlightsPageLocators.clickoutsidePopup).click();
        }		
	}
    
	/*public void GoWorkPopupMethod() 
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.GoWorkPopup);
		driver.findElement(FlightsPageLocators.GoWorkPopup).click();
	}*/
	/*
	public void pushNotificationButton()
	{
		if(driver.findElements(FlightsPageLocators.pushNotificationButton).size()>0)
        {
			driver.findElement(FlightsPageLocators.pushNotificationButton).click();
        }
		/*WaitUtil.waitForElementClickable(driver, FlightsPageLocators.pushNotificationButton);
		driver.findElement(FlightsPageLocators.pushNotificationButton).click();*/
	/*}
    
	public void clickFlightsTab() 
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.flightsTab);
		driver.findElement(FlightsPageLocators.flightsTab).click();
	}
	
	public void enterFromCity(String city) 
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.fromCity);
		driver.findElement(FlightsPageLocators.fromCity).click();

		WaitUtil.waitForElementVisible(driver, FlightsPageLocators.fromInput);
		driver.findElement(FlightsPageLocators.fromInput).sendKeys(city);
		
		By SelectFromCity=(By.xpath("//div[@class=\"revampedSearchSuggestionMain\"]/descendant::span[contains(text(),'"+city+"')]"));
		WaitUtil.waitForElementClickable(driver, SelectFromCity);
        driver.findElement(SelectFromCity).click();

	}	

	public void enterToCity(String city) 
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.toCity);
		driver.findElement(FlightsPageLocators.toCity).click();
		WaitUtil.waitForElementVisible(driver, FlightsPageLocators.toInput);
		driver.findElement(FlightsPageLocators.toInput).sendKeys(city);
		
		By SelectToCity=(By.xpath("//div[@class=\"revampedSearchSuggestionMain\"]/descendant::span[contains(text(),'"+city+"')]"));
		WaitUtil.waitForElementClickable(driver, SelectToCity);
        driver.findElement(SelectToCity).click();

	}

	public void selectDepartureDate(String monthYear, String date)
	{
	        WaitUtil.waitForElementClickable(driver, FlightsPageLocators.departureDate);
	        driver.findElement(FlightsPageLocators.departureDate).click();

	        while(true)
	        {
	            WaitUtil.waitForElementVisible(driver,FlightsPageLocators.calendarMonth);

	            String currentMonth =driver.findElement(FlightsPageLocators.calendarMonth).getText();

	            if(currentMonth.contains(monthYear))
	            {
	                break;
	            }
	            else
	            {
	                WaitUtil.waitForElementClickable(driver,FlightsPageLocators.nextMonthButton);

	                driver.findElement(FlightsPageLocators.nextMonthButton).click();
	            }
	        }

	        By selectDate = By.xpath("//div[contains(@class,'DayPicker-Day')]//p[text()='"+date+"']");

	        WaitUtil.waitForElementClickable(driver, selectDate);

	        driver.findElement(selectDate).click();
	        System.out.println("Departure date selected as:"+selectDate);
	}	
	
	public void selectReturnDate(String monthYear, String date)
    {

        WaitUtil.waitForElementClickable(driver, FlightsPageLocators.returnDate);
        driver.findElement(FlightsPageLocators.returnDate).click();

        while(true)
        {
            WaitUtil.waitForElementVisible(driver,FlightsPageLocators.calendarMonth);

            String currentMonth =driver.findElement(FlightsPageLocators.calendarMonth).getText();

            if(currentMonth.contains(monthYear))
            {
                break;
            }
            else
            {
                WaitUtil.waitForElementClickable(driver,FlightsPageLocators.nextMonthButton);

                driver.findElement(FlightsPageLocators.nextMonthButton).click();
                break;
            }
        }

        By selectDate = By.xpath("//div[contains(@class,'DayPicker-Day')]//p[text()='"+date+"']");

        WaitUtil.waitForElementClickable(driver, selectDate);

        driver.findElement(selectDate).click();
        System.out.println("Return date selected as:"+selectDate);
    }
	
    
	public void selectTravellers(String noofadults)
	{
	          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.travellers);
	          driver.findElement(FlightsPageLocators.travellers).click();  	          
	          
	          
	          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.adults);
	          List<WebElement> adults =driver.findElements(FlightsPageLocators.adults);
	          for(WebElement element : adults)
	          {
	        	  if(element.getText().equals(noofadults)) 
	        	  {
	        	        element.click();
	        	        break;
	        	  }
	          }
	          System.out.println("Adults selected from travellers :"+noofadults);
	 }
	
	public void selectChildren(String noofchildren)
    {
          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.travellers);
          driver.findElement(FlightsPageLocators.travellers).click();
          
          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.children);
          List<WebElement> children =driver.findElements(FlightsPageLocators.children);
          for(WebElement element : children)
          {
        	  if(element.getText().equals(noofchildren)) 
        	  {
        	        element.click();
        	        break;
        	  }
          }
          System.out.println("Children selected from travellers:"+noofchildren);
    } 
	
	public void selectInfants(String noofinfants)
    {
          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.travellers);
          driver.findElement(FlightsPageLocators.travellers).click();
          
          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.infants);
          List<WebElement> infants =driver.findElements(FlightsPageLocators.infants);
          for(WebElement element : infants)
          {
        	  if(element.getText().equals(noofinfants)) 
        	  {
        	        element.click();
        	        break;
        	  }
          }
          System.out.println("Infants selected from travellers:"+noofinfants);
         
    }  
	   
	
	public void selectTravelClass(String travelclassasinput) throws InterruptedException
    {
		  WaitUtil.waitForElementClickable(driver, FlightsPageLocators.travellers);
          driver.findElement(FlightsPageLocators.travellers).click();
          
          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.travelclass);
          List<WebElement> tclass =driver.findElements(FlightsPageLocators.travelclass);
          for(WebElement element : tclass)
          {
        	  if(element.getText().equals(travelclassasinput)) 
        	  {
        	        element.click();
        	        break;
        	  }
          }
          System.out.println("Travel Class is selcted as:"+travelclassasinput);
          
    }
	public void applybutton() throws InterruptedException 
	{	
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.applyButton);		
   	    driver.findElement(FlightsPageLocators.applyButton).click();
     	//scrollPage(driver,220);
   
	}  	
	public void BottomPopupMethod()
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.BottomPopup);		
   	    driver.findElement(FlightsPageLocators.BottomPopup).click();
	}
	

        public void clickSearch() throws InterruptedException 
	    {
        	
	    	 WaitUtil.waitForElementClickable(driver, FlightsPageLocators.searchButton);
	    	 driver.findElement(FlightsPageLocators.searchButton).click();
	    	 scrollPage(driver,800);
	    	 
	    }
         
	     public void GotItPopupOnSerachFlightButton() 
	     {
	    	 if(driver.findElements(FlightsPageLocators.GotItPopupOnSeachFlight).size()>0)
	         {
	 			driver.findElement(FlightsPageLocators.GotItPopupOnSeachFlight).click();
	         }
	    	 
	    	/* WaitUtil.waitForElementClickable(driver, FlightsPageLocators.GotItPopupOnSeachFlight);
	    	 driver.findElement(FlightsPageLocators.GotItPopupOnSeachFlight).click();*/

	    /* }*/
	     
	
	
	public WebDriver driver;
	public WebDriverWait wait1;
	public static JavascriptExecutor js;
	// Constructor
	public FlightsPage() 
	{
		 this.driver = DriverFactory.getDriver();

		    if(driver == null)
		    {
		        throw new RuntimeException("Driver is NULL! Initialize in BaseTest");
		    }

		    this.wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		    this.js = (JavascriptExecutor) driver;
	}
	// ================= POPUPS =================
	public void InitialPopup() 
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.Initialpopup);
   	    driver.findElement(FlightsPageLocators.Initialpopup).click(); 
		/*if(driver.findElements(FlightsPageLocators.Initialpopup).size() > 0)
		    {
		        driver.findElement(FlightsPageLocators.Initialpopup).click();
		    }	*/			
	}

	public void InternationalSalePopup() 
	{	
		
		    if(driver.findElements(FlightsPageLocators.InternationalSale).size() > 0)
		    {
		        driver.findElement(FlightsPageLocators.InternationalSale).click();
		    }		
	}

	public void InternationalSalePopupClose() 
	{
		 if(driver.findElements(FlightsPageLocators.InternationalSaleClose).size() > 0)
		    {
		        driver.findElement(FlightsPageLocators.InternationalSaleClose).click();
		    }			
	}
	public void GoWorkPopupMethod()
	{
	    if(driver.findElements(FlightsPageLocators.GoWorkPopup).size()>0)
	    {
	        driver.findElement(FlightsPageLocators.GoWorkPopup).click();
	    }
	}
	
	public void handleGoWorkPopup()
	{
	    try
	    {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

	        WebElement popup = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(text(),'GO WORK')]")));

	        js = (JavascriptExecutor) driver;

	        js.executeScript("arguments[0].click();", popup);

	        System.out.println("Popup clicked using JS");
	        

	    }
	    catch(Exception e)
	    {
	        System.out.println("Popup not found");
	    }
	}
	public void clickOutside() 
	{
	    Actions act = new Actions(driver);	    
	    act.moveByOffset(10, 10).click().perform(); // click anywhere
	}
	public void OutsideClick() 
	{  
		if(driver.findElements(FlightsPageLocators.OutsidePopup).size()>0)
        {
			driver.findElement(FlightsPageLocators.OutsidePopup).click();
        }	
		
	}

	public void clickFlightsTab() 
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.flightsTab);
		driver.findElement(FlightsPageLocators.flightsTab).click();
	}
	
	public void clickoutsidePopup()
	{
		if(driver.findElements(FlightsPageLocators.clickoutsidePopup).size()>0)
        {
			driver.findElement(FlightsPageLocators.clickoutsidePopup).click();
        }		
	}
	public void Pantipopupmethod()
	{
		if(driver.findElements(FlightsPageLocators.Pantipopup).size()>0)
        {
			driver.findElement(FlightsPageLocators.Pantipopup).click();
        }	
	}
	/*public void handleGoWorkPopup()
	{
	    if(driver.findElements(goWorkPopup).size() > 0)
	    {
	        driver.findElement(goWorkPopup).click();
	    }
	}*/
	/*public void GoWorkPopupMethod() 
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.GoWorkPopup);
		driver.findElement(FlightsPageLocators.GoWorkPopup).click();
	}*/
    
	public void enterFromCity(String city) 
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.fromCity);
		driver.findElement(FlightsPageLocators.fromCity).click();

		WaitUtil.waitForElementVisible(driver, FlightsPageLocators.fromInput);
		driver.findElement(FlightsPageLocators.fromInput).sendKeys(city);

		//WaitUtil.waitForElementVisible(driver, FlightsPageLocators.SelectFromCity);
		//driver.findElement(FlightsPageLocators.SelectFromCity).click();
		//driver.findElement(By.xpath("//li[contains(text(),'"+city+"')]")).click();
		By SelectFromCity=(By.xpath("//div[@class=\"revampedSearchSuggestionMain\"]/descendant::span[contains(text(),'"+city+"')]"));
		WaitUtil.waitForElementClickable(driver, SelectFromCity);
        driver.findElement(SelectFromCity).click();

	}
	public void enternewFromCity(String city)
	{
	    WebElement from = wait1.until(ExpectedConditions.presenceOfElementLocated(FlightsPageLocators.newfromCity));

	    try 
	    {
	        wait1.until(ExpectedConditions.elementToBeClickable(from)).click();
	    } 
	    catch (Exception e) 
	    {
	        // Fallback if blocked
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", from);
	    }

	    WebElement input = wait1.until(ExpectedConditions.visibilityOfElementLocated(FlightsPageLocators.fromInput));

	    input.sendKeys(city);

	    By SelectFromCity=(By.xpath("//div[@class=\"revampedSearchSuggestionMain\"]/descendant::span[contains(text(),'"+city+"')]"));
		WaitUtil.waitForElementClickable(driver, SelectFromCity);
        driver.findElement(SelectFromCity).click();
	}
	public void enterSecondFromCity(String city)
	{
	    WebElement from = wait1.until(ExpectedConditions.presenceOfElementLocated(FlightsPageLocators.secondfromCity));

	    try 
	    {
	        wait1.until(ExpectedConditions.elementToBeClickable(from)).click();
	    } 
	    catch (Exception e) 
	    {
	        // Fallback if blocked
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", from);
	    }

	    WebElement input = wait1.until(ExpectedConditions.visibilityOfElementLocated(FlightsPageLocators.fromInput));

	    input.sendKeys(city);

	    By SelectFromCity=(By.xpath("//div[@class=\"revampedSearchSuggestionMain\"]/descendant::span[contains(text(),'"+city+"')]"));
		WaitUtil.waitForElementClickable(driver, SelectFromCity);
        driver.findElement(SelectFromCity).click();
	}
	
	// Select From City
   /* public void selectFromCity(String city) 
    {

        driver.findElement(FlightsPageLocators.fromField).click();

        WebElement input = driver.findElement(FlightsPageLocators.cityInput);

        input.sendKeys(Keys.CONTROL + "a");
        input.sendKeys(Keys.DELETE);

        input.sendKeys(city);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        List<WebElement> suggestions =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(FlightsPageLocators.citySuggestions));

        for(WebElement option : suggestions) {

            if(option.getText().contains(city)) {

                option.click();
                break;

            }

        }

    }*/
	public void enterFromInvalidCity()
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.DefaultFromInput);
		WebElement from = driver.findElement(FlightsPageLocators.DefaultFromInput);

        js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].removeAttribute('readonly')", from);

        from.clear();
        //from.sendKeys(invalidcity);
		
	}
	
	 // Select To City
    /*public void selectToCity(String city) {

        driver.findElement(FlightsPageLocators.toField).click();

        WebElement input = driver.findElement(FlightsPageLocators.cityInput);

        input.sendKeys(Keys.CONTROL + "a");
        input.sendKeys(Keys.DELETE);

        input.sendKeys(city);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        List<WebElement> suggestions =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(FlightsPageLocators.citySuggestions));

        for(WebElement option : suggestions) {

            if(option.getText().contains(city)) {

                option.click();
                break;

            }

        }

    }*/


	public void enterToInvalidCity()
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.DefaultToInput);
		WebElement to = driver.findElement(FlightsPageLocators.DefaultToInput);

        js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].removeAttribute('readonly')", to);

        to.clear();
        //to.sendKeys(invalidcity);
	}

	public void enterToCity(String city) 
	{
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.toCity);
		driver.findElement(FlightsPageLocators.toCity).click();

		WaitUtil.waitForElementVisible(driver, FlightsPageLocators.toInput);
		driver.findElement(FlightsPageLocators.toInput).sendKeys(city);

		//WaitUtil.waitForElementVisible(driver, FlightsPageLocators.SelectToCity);
		//driver.findElement(FlightsPageLocators.SelectToCity).click();
		By SelectToCity=(By.xpath("//div[@class=\"revampedSearchSuggestionMain\"]/descendant::span[contains(text(),'"+city+"')]"));
		WaitUtil.waitForElementClickable(driver, SelectToCity);
        driver.findElement(SelectToCity).click();

	}
	public void enternewToCity(String city)
	{
	    WebElement to = wait1.until(ExpectedConditions.presenceOfElementLocated(FlightsPageLocators.newtoCity));

	    try 
	    {
	        wait1.until(ExpectedConditions.elementToBeClickable(to)).click();
	    } 
	    catch (Exception e) 
	    {
	        // Fallback if blocked
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", to);
	    }

	    WebElement input = wait1.until(ExpectedConditions.visibilityOfElementLocated(FlightsPageLocators.toInput));

	    input.sendKeys(city);

	    By SelectToCity=(By.xpath("//div[@class=\"revampedSearchSuggestionMain\"]/descendant::span[contains(text(),'"+city+"')]"));
		WaitUtil.waitForElementClickable(driver, SelectToCity);
        driver.findElement(SelectToCity).click();
	}
	public void enterSecondToCity(String city)
	{
	    WebElement to = wait1.until(ExpectedConditions.presenceOfElementLocated(FlightsPageLocators.secondtoCity));

	    try 
	    {
	        wait1.until(ExpectedConditions.elementToBeClickable(to)).click();
	    } 
	    catch (Exception e) 
	    {
	        // Fallback if blocked
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", to);
	    }

	    WebElement input = wait1.until(ExpectedConditions.visibilityOfElementLocated(FlightsPageLocators.toInput));

	    input.sendKeys(city);

	    By SelectToCity=(By.xpath("//div[@class=\"revampedSearchSuggestionMain\"]/descendant::span[contains(text(),'"+city+"')]"));
		WaitUtil.waitForElementClickable(driver, SelectToCity);
        driver.findElement(SelectToCity).click();
	}
	

	public void selectDepartureDate(String monthYear, String date)
	    {

	        WaitUtil.waitForElementClickable(driver, FlightsPageLocators.departureDate);
	        driver.findElement(FlightsPageLocators.departureDate).click();
	        

	        while(true)
	        {
	            WaitUtil.waitForElementVisible(driver,FlightsPageLocators.calendarMonth);

	            String currentMonth =driver.findElement(FlightsPageLocators.calendarMonth).getText();

	            if(currentMonth.contains(monthYear))
	            {
	                break;
	            }
	            else
	            {
	                WaitUtil.waitForElementClickable(driver,FlightsPageLocators.nextMonthButton);

	                driver.findElement(FlightsPageLocators.nextMonthButton).click();
	            }
	        }

	        /*By selectDate = By.xpath("//div[contains(@class,'DayPicker-Day')]//p[text()='"+date+"']");       
	        

	        WaitUtil.waitForElementClickable(driver, selectDate);

	        driver.findElement(selectDate).click();*/
	        

	        String xpath = "//div[text()='" + monthYear + "']" +
	                       "/ancestor::div[contains(@class,'DayPicker-Month')]" +
	                       "//p[text()='" + date + "']";

	        By selectDate = By.xpath(xpath);
	        WaitUtil.waitForElementClickable(driver, selectDate);

	        driver.findElement(selectDate).click();
	        
	        System.out.println("Departure date selected as:"+selectDate);
	    }
	public void selectDateFromCalendar(String date) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    LocalDate localDate = LocalDate.parse(date);

	    String day = String.valueOf(localDate.getDayOfMonth());
	    String month = localDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
	    String year = String.valueOf(localDate.getYear());

	    String monthYear = month + " " + year;

	    // 🔁 Navigate to correct month
	    while (driver.findElements(By.xpath("//div[text()='" + monthYear + "']")).isEmpty()) {
	        driver.findElement(By.xpath("//span[contains(@class,'next')]")).click();
	    }

	    // ✅ Select correct date (avoid disabled dates)
	    String xpath = "//div[text()='" + monthYear + "']" +
	                   "/ancestor::div[contains(@class,'DayPicker-Month')]" +
	                   "//p[text()='" + day + "' and not(contains(@class,'disabled'))]";

	    By dateLocator = By.xpath(xpath);

	    wait.until(ExpectedConditions.elementToBeClickable(dateLocator)).click();
	}
	
	public void selectJourneyDates(String departureDate, String returnDate) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'DayPicker')]")));

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    // Click departure field (opens calendar)
	    driver.findElement(By.xpath("//span[contains(text(),'Departure')]")).click();

	    // Select departure date
	    selectDateFromCalendar(departureDate);

	    // Select return date
	    selectDateFromCalendar(returnDate);
	}
	
	
	
	
	public void pushNotificationButton()
	{
		if(driver.findElements(FlightsPageLocators.pushNotificationButton).size()>0)
        {
			driver.findElement(FlightsPageLocators.pushNotificationButton).click();
        }
		/*WaitUtil.waitForElementClickable(driver, FlightsPageLocators.pushNotificationButton);
		driver.findElement(FlightsPageLocators.pushNotificationButton).click();*/
	}
	/*public void selectReturnDate(String month,String day)
	{
		 WaitUtil.waitForElementClickable(driver, FlightsPageLocators.returnDate);
	    driver.findElement(FlightsPageLocators.returnDate).click();

	    while(true)
	    {

	        String text = driver.findElement(FlightsPageLocators.calendarMonth).getText();

	        if(text.contains(month))
	        {
	            break;
	        }
	        else
	        {
	        	 WaitUtil.waitForElementClickable(driver,FlightsPageLocators.nextMonthButton);
	             driver.findElement(FlightsPageLocators.nextMonthButton).click();
	        }
	    }
	    //driver.findElement(By.tagName("body")).click();
	    By selectDate = By.xpath("//div[contains(@class,'DayPicker-Day')]//p[text()='"+day+"']");

        WaitUtil.waitForElementClickable(driver, selectDate);

        driver.findElement(selectDate).click();

	}*/
	public void selectReturnDate(String monthYear, String date)
    {

        WaitUtil.waitForElementClickable(driver, FlightsPageLocators.returnDate);
        driver.findElement(FlightsPageLocators.returnDate).click();

        while(true)
        {
            WaitUtil.waitForElementVisible(driver,FlightsPageLocators.calendarMonth);

            String currentMonth =driver.findElement(FlightsPageLocators.calendarMonth).getText();

            if(currentMonth.contains(monthYear))
            {
                break;
            }
            else
            {
                WaitUtil.waitForElementClickable(driver,FlightsPageLocators.nextMonthButton);

                driver.findElement(FlightsPageLocators.nextMonthButton).click();
                break;
            }
        }

        By selectDate = By.xpath("//div[contains(@class,'DayPicker-Day')]//p[text()='"+date+"']");

        WaitUtil.waitForElementClickable(driver, selectDate);

        driver.findElement(selectDate).click();
        System.out.println("Return date selected as:"+selectDate);
    }

	
	
    
	public void selectTravellers(String noofadults)
	    {
	          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.travellers);
	          driver.findElement(FlightsPageLocators.travellers).click();
	          /*try 
	          {
	        	  scrollPage(driver,800);
	          } 
	          catch (InterruptedException e) 
	          {
				// TODO Auto-generated catch block
				e.printStackTrace();
	          }*/
	          
	          
	          
	          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.adults);
	          List<WebElement> adults =driver.findElements(FlightsPageLocators.adults);
	          for(WebElement element : adults)
	          {
	        	  if(element.getText().equals(noofadults)) 
	        	  {
	        	        element.click();
	        	        break;
	        	  }
	          }
	          System.out.println("Adults selected from travellers :"+noofadults);
	    }
	public void selectChildren(String noofchildren)
    {
          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.travellers);
          driver.findElement(FlightsPageLocators.travellers).click();
          
          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.children);
          List<WebElement> children =driver.findElements(FlightsPageLocators.children);
          for(WebElement element : children)
          {
        	  if(element.getText().equals(noofchildren)) 
        	  {
        	        element.click();
        	        break;
        	  }
          }
          System.out.println("Children selected from travellers:"+noofchildren);
    } 
	
	public void selectInfants(String noofinfants)
    {
          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.travellers);
          driver.findElement(FlightsPageLocators.travellers).click();
          
          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.infants);
          List<WebElement> infants =driver.findElements(FlightsPageLocators.infants);
          for(WebElement element : infants)
          {
        	  if(element.getText().equals(noofinfants)) 
        	  {
        	        element.click();
        	        break;
        	  }
          }
          System.out.println("Infants selected from travellers:"+noofinfants);
         
    }  
	   
	
	public void selectTravelClass(String travelclassasinput)
    {
		 
		  WaitUtil.waitForElementClickable(driver, FlightsPageLocators.travellers);
          driver.findElement(FlightsPageLocators.travellers).click();
          
          WaitUtil.waitForElementClickable(driver, FlightsPageLocators.travelclass);
          List<WebElement> tclass =driver.findElements(FlightsPageLocators.travelclass);
          for(WebElement element : tclass)
          {
        	  if(element.getText().equals(travelclassasinput)) 
        	  {
        	        element.click();
        	        break;
        	  }
          }
          System.out.println("Travel Class is selcted as:"+travelclassasinput);
    } 
	public void applybutton() throws InterruptedException
	{
		
		WaitUtil.waitForElementClickable(driver, FlightsPageLocators.applyButton); 
		//WebElement applybtn =(WebElement)FlightsPageLocators.applyButton;
         //js.executeScript("arguments[0].scrollIntoView(true);", applybtn);
         
		//JavascriptExecutor js = (JavascriptExecutor) driver;

		//js.executeScript("arguments[0].scrollIntoView(true);", element);
		
   	    driver.findElement(FlightsPageLocators.applyButton).click();
   
	}
	  	

        public void clickSearch() throws InterruptedException 
	    {
        	
	    	 WaitUtil.waitForElementClickable(driver, FlightsPageLocators.searchButton);
	    	 driver.findElement(FlightsPageLocators.searchButton).click();
	    	 scrollPage(driver,800);
	    }

	     public void LockpricesAndPayLaterButton()
	     {
	    	 if(driver.findElements(FlightsPageLocators.LockpricesAndPayLaterButton).size()>0)
	         {
	 			driver.findElement(FlightsPageLocators.LockpricesAndPayLaterButton).click();
	         }
	    	 /*WaitUtil.waitForElementClickable(driver, FlightsPageLocators.LockpricesAndPayLaterButton);
	    	 driver.findElement(FlightsPageLocators.LockpricesAndPayLaterButton).click();*/
	     }
	     
	    public static void scrollPage(WebDriver driver, int pixels) throws InterruptedException 
	    {  	   
	    	  
			   try 
	    	   {
					js = (JavascriptExecutor) driver;
				} 
	    	   catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    	    
	    	    for (int i = 1; i <= 10; i++) 
	    	    {
	    	        js.executeScript("window.scrollTo(0," + (i * 300) + ");");
	    	        Thread.sleep(500);  // wait for content to load
	    	    }    	 

	    }
	    
	    
	    public String getErrorMessage()
	    {
	        if(driver.findElements(FlightsPageLocators.errorMsg).size() > 0)
	        {
	            return driver.findElement(FlightsPageLocators.errorMsg).getText();
	        }
	        else
	        {
	            return "";
	        }
	    }
	    
	    public void selectCityFromSuggestion(String city)
	    {
	        By option = By.xpath("//li[contains(text(),'"+city+"')]");

	        WaitUtil.waitForElementClickable(driver, option);

	        driver.findElement(option).click();
	    }
	    
	    /*public void clearFieldsFromAndTo()
	    {

	    	    js = (JavascriptExecutor) driver;

	    	    // FROM field
	    	    
	    	    WaitUtil.waitForElementClickable(driver, FlightsPageLocators.fromCity);
	    		driver.findElement(FlightsPageLocators.fromCity).click();

	    		WaitUtil.waitForElementVisible(driver, FlightsPageLocators.fromInput);    		
	    	    By fromLocator = (By)driver.findElement(FlightsPageLocators.fromInput);

	    	    js.executeScript("arguments[0].removeAttribute('readonly')",driver.findElement(fromLocator));

	    	    driver.findElement(fromLocator).click();
	    	    driver.findElement(fromLocator).sendKeys(Keys.CONTROL + "a");
	    	    driver.findElement(fromLocator).sendKeys(Keys.DELETE);

	    	    

	    	    // TO field

	    	    WaitUtil.waitForElementClickable(driver, FlightsPageLocators.toCity);
	    		driver.findElement(FlightsPageLocators.toCity).click();

	    		WaitUtil.waitForElementVisible(driver, FlightsPageLocators.toInput);    		
	    	    By toLocator = (By)driver.findElement(FlightsPageLocators.toInput);

	    	    js.executeScript("arguments[0].removeAttribute('readonly')",driver.findElement(toLocator));

	    	    driver.findElement(toLocator).click();
	    	    driver.findElement(toLocator).sendKeys(Keys.CONTROL + "a");
	    	    driver.findElement(toLocator).sendKeys(Keys.DELETE);

	    }
	    public boolean areCityFieldsEmpty()
	    {
	        String fromValue = driver.findElement(FlightsPageLocators.fromInput).getAttribute("value");

	        String toValue = driver.findElement(FlightsPageLocators.toInput).getAttribute("value");

	        return fromValue.isEmpty() && toValue.isEmpty();
	    }*/
	    
	 // ── Blank Field Helpers ───────────────────────────────────────

	    public void clearFrom() {
	    	
	    	WaitUtil.waitForElementClickable(driver, FlightsPageLocators.fromCity);
    		driver.findElement(FlightsPageLocators.fromCity).click();    		
	        WebElement el = wait1.until(ExpectedConditions.visibilityOfElementLocated(FlightsPageLocators.fromInput));
	        el.click();
	        el.sendKeys(Keys.CONTROL + "a");
	        el.sendKeys(Keys.DELETE);
	    }

	    public void clearTo() {
	    	WaitUtil.waitForElementClickable(driver, FlightsPageLocators.toCity);
    		driver.findElement(FlightsPageLocators.toCity).click();    		
	        WebElement el = wait1.until(ExpectedConditions.visibilityOfElementLocated(FlightsPageLocators.toInput));
	        el.click();
	        el.sendKeys(Keys.CONTROL + "a");
	        el.sendKeys(Keys.DELETE);
	    }

	    // Validate field is actually empty
	    public boolean isFromEmpty() {
	        String value = driver.findElement(FlightsPageLocators.fromInput).getAttribute("value");
	        return value == null || value.trim().isEmpty();
	    }

	    public boolean isToEmpty() {
	        String value = driver.findElement(FlightsPageLocators.toInput).getAttribute("value");
	        return value == null || value.trim().isEmpty();
	    }

	    // Get validation message 
	    public String getFromValidationMessage() {
	        return driver.findElement(FlightsPageLocators.fromInput).getAttribute("validationMessage");
	    }

	    public String getToValidationMessage() {
	        return driver.findElement(FlightsPageLocators.toInput).getAttribute("validationMessage");
	    }
	    
	    
	    
	    public String samecities()
	    {
	    	 WaitUtil.waitForElementClickable(driver, FlightsPageLocators.sameFromToCities);
	    	 String samecitieserrormsg=driver.findElement(FlightsPageLocators.sameFromToCities).getText();
			 return samecitieserrormsg;
	    	
	    }
	    
	    public void swapButtonToChangeCities()
	    {    	
	    	WaitUtil.waitForElementClickable(driver, FlightsPageLocators.swapButton);
			driver.findElement(FlightsPageLocators.swapButton).click();	  	
	    }
	    
	    public String getFromCityValue()
	    {
	         WebElement Fcity=driver.findElement(FlightsPageLocators.fromInput);
	         return Fcity.getAttribute("value");
	    }

	    public String getToCityValue()
	    {
	        return driver.findElement(FlightsPageLocators.toInput).getAttribute("value");
	    }
	    
	    
	    public String swapButtonMethodFrom()
	    {
	    	
	    	WaitUtil.waitForElementClickable(driver, FlightsPageLocators.fromCity);
			driver.findElement(FlightsPageLocators.fromCity).click();			
	    	WaitUtil.waitForElementClickable(driver, FlightsPageLocators.fromInput);
	    	String FromCityName=driver.findElement(FlightsPageLocators.fromInput).getAttribute("value");
	    	return FromCityName;
	    }
	    public String swapButtonMethodTo()
	    {	
	    	WaitUtil.waitForElementClickable(driver, FlightsPageLocators.toCity);
	    	removeOverlay();
			driver.findElement(FlightsPageLocators.toCity).click();
			
	    	WaitUtil.waitForElementClickable(driver, FlightsPageLocators.toInput);
	    	String ToCityName=driver.findElement(FlightsPageLocators.toInput).getText();
	    	return ToCityName;
	    	
	    }
	    public void removeOverlay()
	    {
	        try 
	        {
	            driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
	        } 
	        catch(Exception e) {}

	        try 
	        {
	            js = (JavascriptExecutor) driver;
	            js.executeScript("document.activeElement.blur();");
	        } catch(Exception e) {}
	    }	
	    public void actualSwappingMethod()
	    {
	    	String FromCityName=swapButtonMethodFrom();
	    	String ToCityName= swapButtonMethodTo();
	    	swapButtonMethodTo();
	    	WaitUtil.waitForElementClickable(driver, FlightsPageLocators.swapButton);
			driver.findElement(FlightsPageLocators.swapButton).click();	
			
	    	String temp;
	    	temp=FromCityName;
	    	FromCityName=ToCityName;
	    	ToCityName=temp;
	    }	
	    	
	    	
	    	
	    	
	    
	    		


	   // ── Navigation Validation ─────────────────────────────────

	    // Check URL
	    WebDriverWait wait   = new WebDriverWait(driver, Duration.ofSeconds(30));   
	    public String getCurrentUrl() 
	    {
	        return driver.getCurrentUrl();
	    }

	    // Check Page Title
	    public String getPageTitle() 
	    {
	        return driver.getTitle();
	    }

	    // Wait for URL to contain keyword
	    public boolean isUrlContains(String keyword) throws TimeoutException 
	    {
	        wait1.until(ExpectedConditions.urlContains(keyword));
			return true;
	    }

	    // Full navigation check — URL + page load + element
	    public boolean isNavigatedToResultsPage() throws TimeoutException 
	    {
	        // 1. URL must change
			wait1.until(ExpectedConditions.urlContains("flight/search"));

			// 2. Page must fully load
			wait1.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));

			// 3. Key element must appear
			wait1.until(ExpectedConditions.visibilityOfElementLocated(FlightsPageLocators.flightResults));

			return true;
	    }

	    /*// Count flight results on new page
	    public int getFlightResultsCount()
	    {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(FLIGHT_CARD));
	        return driver.findElements(FLIGHT_CARD).size();
	    }*/	
	    // ================= TRIP TYPES =================
	    public void selectOneWayTrip()
	    {
	        wait1.until(ExpectedConditions.elementToBeClickable(FlightsPageLocators.oneWayTrip)).click();
	    }
	    public boolean isReturnDateInactive()
	    {
	        List<WebElement> elements = driver.findElements(FlightsPageLocators.returnDateField);
            
	        // Case 1: Not present → PASS
	        if(elements.size() == 0)
	        {
	            return true;
	        }

	        WebElement returnDate = elements.get(0);

	        // Case 2: Disabled → PASS
	        if(!returnDate.isEnabled())
	        {
	            return true;
	        }

	        // Case 3: Has disabled attribute → PASS
	        String attr = returnDate.getAttribute("class");
	        if(attr != null && attr.toLowerCase().contains("disabled"))
	        {
	            return true;
	        }

	        return false;
	    }
	    
	    public void selectMultiCity()
	    {
	        wait1.until(ExpectedConditions.elementToBeClickable(FlightsPageLocators.multiCityTrip)).click();
	    }
	    public void clickAddCity()
	    {
	        wait1.until(ExpectedConditions.elementToBeClickable(FlightsPageLocators.addCity)).click();
	    }
	    public void enterSecondRoute(String from, String to)
	    {
	        wait1.until(ExpectedConditions.visibilityOfElementLocated(FlightsPageLocators.secondFrom)).sendKeys(from);
	        wait1.until(ExpectedConditions.visibilityOfElementLocated(FlightsPageLocators.secondTo)).sendKeys(to);
	    }
}




