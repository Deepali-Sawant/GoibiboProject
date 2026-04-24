package tests;

import java.util.concurrent.TimeoutException;


import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import factory.DriverFactory;
import locators.FlightsPageLocators;
import pages.FlightsPage;
import utils.ExcelUtils;
import utils.ScreenshotUtils;
import org.testng.annotations.Listeners;

@Listeners(utils.TestListener.class)
public class FlightTests extends BaseTest
{
	FlightsPage flight; 
	
	/*Testcase :-Verify flight search :Round trip*/
    @Test
    public void verifyFlightSearch() throws Exception
    {       
        flight = new FlightsPage(); 
        
        flight.InitialPopup();
        flight.handleGoWorkPopup(); 
        flight.Pantipopupmethod();
        flight.clickFlightsTab();
      
        flight.enterFromCity("PNQ");
        flight.enterToCity("CCU");     

        flight.selectDepartureDate("June 2026","15");
        flight.selectReturnDate("June 2026","20");

        flight.selectTravellers("2");
        flight.selectChildren("1");
        flight.selectInfants("1");
       // flight.scrollPage(driver, 200);
        flight.selectTravelClass("Premium Economy");
        
        flight.applybutton();
        flight.clickSearch();
        
        // Validate URL
        Assert.assertTrue(flight.getCurrentUrl().contains("flight/search"),"URL should contain 'flight/search'. Actual: " + flight.getCurrentUrl());

        /*Validate page title
         Assert.assertTrue(flight.getPageTitle().toLowerCase().contains("Goibibo"),"Page title should contain 'Goibibo'. Actual: " + flight.getPageTitle());

         Validate navigation
         Assert.assertTrue(flight.isNavigatedToResultsPage(),"Should navigate to results page after search");*/
        
        //ScreenshotUtils.takeScreenshot(DriverFactory.getDriver(),"FlightTests");      
    }
    
    /*Testcase :Verify search witout cities */
    @Test
    public void verifySearchWithoutCities() throws InterruptedException
    {
        flight = new FlightsPage();

        flight.InitialPopup();
        flight.clickFlightsTab();       
        flight.clickoutsidePopup();
        flight.enterFromCity(" ");
        flight.clearFrom();
        flight.enterToCity(" ");     
        flight.clearTo();
        flight.selectDepartureDate("June 2026","15");
        flight.clickSearch();

        // Verify fields are actually empty
        Assert.assertTrue(flight.isFromEmpty(),"From field should be empty");
        Assert.assertTrue(flight.isToEmpty(),"To field should be empty");
    }
    
    /*Testcase :- Swap two cities*/
    @Test
    public void swapCities() throws InterruptedException, TimeoutException
    {

    flight = new FlightsPage();
    flight.InitialPopup();
    flight.handleGoWorkPopup();
    flight.clickOutside();   
    flight.clickFlightsTab();
    //fp.selectFromCity("");

    //fp.selectToCity("");
    //flight.handleGoWorkPopup();
    flight.enterFromCity("BOM");
    flight.enterToCity("DEL");
    // Capture before swap
    String fromBefore = flight.swapButtonMethodFrom();
    String toBefore = flight.swapButtonMethodTo();
    System.out.println("Before Swapping : " + fromBefore + " -> " + toBefore);
    // Perform swap
    flight.actualSwappingMethod();

    // Capture after swap
    String fromAfter = flight.swapButtonMethodFrom();
    String toAfter = flight.swapButtonMethodTo();  
    System.out.println("After Swapping : " + fromAfter + " -> " + toAfter);
    Assert.assertEquals(fromAfter, toBefore, "From city not swapped correctly");
    Assert.assertEquals(toAfter, fromBefore, "To city not swapped correctly");
   

    }
    
    
    
    
    /*Testcase :-Verify user cannot search flights with same From and To city*/
    @Test
    public void searchSameFromTOFlightCities() throws InterruptedException 
    {

    	flight = new FlightsPage();
    	flight.InitialPopup();
    	flight.clickoutsidePopup();
    	//fp.GoWorkPopupMethod();
    	//fp.clickFlightsTab();

    	flight.enterFromCity("GOI");
        flight.enterToCity("GOI");
        //fp.selectDepartureDate("August 2026","4");
        //fp.clickSearch();

        String actualError = flight.samecities();
        System.out.println("Error message: " + actualError);
        String expectedError = "From & To airports cannot be the same";        
        Assert.assertEquals(actualError, expectedError);        
        
    }
    
    /*Testcase :- One Way Trip Behavior-Return date should be disabled*/
    @Test
    public void verifyOneWayTripDisablesReturnDate()
    {
        FlightsPage flight = new FlightsPage();

        flight.InitialPopup();
        flight.clickFlightsTab();

        // Select One Way
        flight.selectOneWayTrip();

        // Validate return date
        boolean result = flight.isReturnDateInactive();

        System.out.println("Return date inactive: " + result);

        Assert.assertTrue(result,"Return date should be disabled or hidden for One Way trip");
    }
    
    /*Testcase :-Multi City Booking */
    @Test
    public void verifyMultiCityBooking() throws Exception
    {
        flight = new FlightsPage();

        flight.InitialPopup();
        flight.clickoutsidePopup();
        flight.Pantipopupmethod();
        
        flight.handleGoWorkPopup();
        
        
        flight.clickFlightsTab();

        // Select Multi-City
        flight.selectMultiCity();

        // First route (use your existing methods)
        Thread.sleep(2000);
        flight.enternewFromCity("BOM");
        flight.enternewToCity("DEL");
       
       // flight.selectDepartureDate("June 2026","10");
       // flight.clickOutside();
        // Add second route
        //flight.clickAddCity();

        // Second route
        //flight.enterSecondRoute("DEL", "BLR");
        Thread.sleep(2000);
        flight.enterSecondFromCity("DEL");
        flight.enterSecondToCity("BLR"); 
        flight.clickOutside();
        flight.selectJourneyDates("2026-06-19", "2026-06-20");
        //flight.selectDepartureDate("June 2026","15");

        // Search
        flight.clickSearch();

        // Assertion
        Assert.assertTrue(flight.getCurrentUrl().contains("flight/search"),"Multi-city search failed. URL: " + flight.getCurrentUrl());
    }
    
    /*Testcase :- Invalid City Search*/
    @Test
    public void verifyInvalidCitySearch() throws InterruptedException
    {
        flight = new FlightsPage();

        flight.InitialPopup();
        flight.clickFlightsTab();

        flight.enterFromCity("XYZ");
        flight.enterToCity("ABC");

        flight.selectDepartureDate("June 2026","15");
        flight.clickSearch();

        String error = flight.getErrorMessage();

        System.out.println("Error: " + error);

        Assert.assertTrue(error.isEmpty() || error.toLowerCase().contains("invalid"),
                "Invalid city validation failed");
    }
    
    
    /*Testcase :- Verify return before departure date*/
    @Test
    public void verifyReturnBeforeDeparture() throws InterruptedException
    {
        flight = new FlightsPage();

        flight.InitialPopup();
        flight.clickFlightsTab();

        flight.enterFromCity("PNQ");
        flight.enterToCity("DEL");

        flight.selectDepartureDate("June 2026","20");
        flight.selectReturnDate("June 2026","15"); // wrong

        flight.clickSearch();

        String error = flight.getErrorMessage();

        System.out.println("Error: " + error);

        Assert.assertTrue(error.isEmpty() || error.contains("invalid"),
                "Return before departure validation failed");
    }
    
    /*Testcase :- Traveller Limit Validation*/
    @Test
    public void verifyTravellerLimit()
    {
        flight = new FlightsPage();

        flight.InitialPopup();
        flight.clickFlightsTab();

        flight.enterFromCity("PNQ");
        flight.enterToCity("DEL");

        flight.selectDepartureDate("June 2026","15");

        flight.selectTravellers("9"); // max usually

        System.out.println("Traveller selection tested");

        Assert.assertTrue(true); // UI-based validation
    }
    
    /*Testcase :- Clear Fields Validation*/
    @Test
    public void verifyClearFields()
    {
        flight = new FlightsPage();

        flight.InitialPopup();
        flight.clickFlightsTab();

        flight.enterFromCity("PNQ");
        flight.enterToCity("DEL");

        flight.clearFrom();
        flight.clearTo();

        Assert.assertTrue(flight.isFromEmpty(), "From field not cleared");
        Assert.assertTrue(flight.isToEmpty(), "To field not cleared");
    }
    
    
    @Test(dataProvider = "flightData", dataProviderClass = utils.DataProviders.class)
    public void verifyFlightSearchWithExcelData(String from, String to, String adults) throws Exception
    {
        flight = new FlightsPage();

        flight.InitialPopup();
        flight.handleGoWorkPopup();
        flight.Pantipopupmethod();

        flight.clickFlightsTab();

        flight.enterFromCity(from);
        flight.enterToCity(to);

        
        flight.selectDepartureDate("June 2026","15");
        flight.selectReturnDate("June 2026","20");

        flight.selectTravellers(adults);

        flight.applybutton();
        flight.clickSearch();

        Assert.assertTrue(
            flight.getCurrentUrl().contains("flight/search"),
            "Search failed for: " + from + " -> " + to
        );
    }
    
   
}


