package locators;

import org.openqa.selenium.By;

public class FlightsPageLocators 
{
    //Popups
	public static By Initialpopup=By.xpath("//span[@class=\"logSprite icClose\"]");
	public static By InternationalSaleClose=By.xpath("//p[@class=\"sc-jlwm9r-1 ewETUe\"]");	
	public static By OutsidePopup=By.xpath("//div[@class=\"fareCardItemContainershowCoachMark \"]/child::div[@class=\"fareCardItem \"]");
	public static By clickoutsidePopup = By.tagName("body");
	public static By InternationalSale=By.xpath("//div[@class=\"sc-jlwm9r-6 sc-jlwm9r-7 jTFFXm fLYAhI\"]");
	//public static By GoWorkPopup=By.xpath("//span[@class=\"bgProperties icon32\"]");
	//public static By GoWorkPopup=By.xpath("class=\"white-space-no-wrap blackText latoBold lineHeight18 darkGreyText appendBottom3 makeFlex hrtlCenter gap4\"");
	//public static By GoWorkPopup =By.xpath("//span[contains(@class,'icon32')]"); 
	public static By GoWorkPopup = By.xpath("//div[contains(@class,'popup') and .//div[text()='GO WORK']]");
	//public static By laterBtn = By.xpath("//div[text()=\"I'll do this later\"]");
	public static By BottomPopup=By.xpath("//Button[@id=\"deny\"]");
	public static By pushNotificationButton=By.xpath("//button[@class=\"button close\"]");
	public static By GotItPopupOnSeachFlight=By.xpath("//span[@class=\"button buttonPrimary pushRight widthFitContent\"]");
	public static By LockpricesAndPayLaterButton=By.xpath("//span[@class=\"bgProperties overlayCrossIcon icon20\"]");
	public static By Pantipopup=By.xpath("//div[@class=\"sc-jlwm9r-0 cFQJyf\"]/child::p[@class=\"sc-jlwm9r-1 ewETUe\"]");
    //From
    public static By flightsTab = By.xpath("//span[text()='Flights']");
    
    public static By fromCity = By.xpath("//input[@id=\"fromCity\"]");
    public static By fromCityText = By.xpath("//span[@data-testid='fromCity']");
    public static By fromInput = By.xpath("//input[@placeholder=\"From\"]");
   
   // public static By newfromCity = By.xpath("//div[@class=\"flt_fsw_inputBox searchCity inactiveWidget \"]/label/span[@class=\"lbl_input appendBottom10\"][1]");
    public static  By newfromCity=By.xpath("//input[@data-cy=\"fromAnotherCity0\"]");                       
    //public static By newtoCity = By.xpath("//div[@class=\"flt_fsw_inputBox searchToCity inactiveWidget activeWidget\"]/label/span[@class=\"lbl_input appendBottom10\"][1]");
    public static By newtoCity=By.xpath("//input[@placeholder=\"To\"]");
    public static By secondfromCity=By.xpath("//div[@class=\"flt_fsw_inputBox searchCity inactiveWidget activeWidget\"]/label/span[@class=\"lbl_input appendBottom10\"]");
    public static By secondtoCity =By.xpath("//div[@class=\"fsw\"]/div/div[2]/div[2]/label/span[@class=\"lbl_input appendBottom10\"]");
    //public static By SelectFromCity =By.xpath("//div[@class=\"revampedSearchSuggestionMain\"]/descendant::span[contains(text(),\"BOM\")]");
    //public static By SelectFromCity=By.xpath("//li[contains(text(),'"+city+"')]");
    //public static By SelectFromCity =By.xpath("//div[@class=\"revampedSearchSuggestionMain\"]/descendant::span[contains(text(),\'"+city+"\')]");
    
    
    public static By DefaultFromInput=By.xpath("//input[@id=\"fromCity\"]");
    public static By DefaultToInput=By.xpath("//input[@id=\"toCity\"]");
    
    //To
    public static By toCity = By.xpath("//input[@id=\"toCity\"]");
    public static By toCityText   = By.xpath("//span[@data-testid='toCity']");
    public static By toInput = By.xpath("//input[@placeholder=\"To\"]");
    //public static By SelectToCity=By.xpath("//div[@class=\"revampedSearchSuggestionMain\"]/descendant::span[contains(text(),\"DEL\")]");
    
    
    
   

       
    
    //Dates
    public static By departureDate = By.xpath("//span[contains(text(),'Departure')]");
    
    
   // public static By departureDate = By.xpath("//div[@data-cy='departureDate']");
    //public static By departureDate=By.xpath("class=\"flt_fsw_inputBox dates inactiveWidget activeWidget");
    
    public static By calendarMonth = By.xpath("//div[contains(@class,'DayPicker-Caption')]");
    public static By nextMonthButton = By.xpath("//span[@aria-label='Next Month']");  
    public static By returnDate = By.xpath("//span[contains(text(),'Return')]");
    
  
    //travellers
    public static By travellers = By.xpath("//span[contains(text(),'Travellers')]");
    public static By adults = By.xpath("//div[@class=\"flt_fsw_inputBox flightTravllers inactiveWidget activeWidget\"]/div[2]/div/ul/li");
    public static By children=By.xpath("//div[@class=\"flt_fsw_inputBox flightTravllers inactiveWidget activeWidget\"]/div[2]/div/div[1]/div/ul[1]/li");
    public static By infants=By.xpath("//div[@class=\"flt_fsw_inputBox flightTravllers inactiveWidget activeWidget\"]/div[2]/div/div[1]/div[2]/ul/li"); 
    
    //travelclass
    public static By travelclass =By.xpath("//ul[@class=\"guestCounter classSelect font12 darkText\"]/li");  
    public static By oneWayTrip = By.xpath("//li[@data-cy='oneWayTrip']");
    public static By returnDateField = By.xpath("//span[@data-cy='returnDate']");
    // Multi-city tab
    public static By multiCityTrip = By.xpath("//li[@data-cy=\"mulitiCityTrip\"]/child::span[@class=\"tabsCircle appendRight5\"]");

    // Add city button
    public static By addCity = By.xpath("//button[contains(text(),'Add City')]");

    // Second row inputs
    public static By secondFrom = By.xpath("//input[@placeholder='From']");
    //public static By secondTo   = By.xpath("(//input[@id=\"toAnotherCity1\"]");
    public static By secondTo = By.xpath("(//input[@id=\"toAnotherCity1\"]");
    //public static By applyButton = By.xpath("//button[contains(text(),\"APPLY\")]");   
    public static By applyButton=By.xpath("//button[contains(text(),'APPLY')]");
    
    //searchflight
    public static By searchButton = By.xpath("//a[contains(text(),\"Search\")]");
    
    
    //public static By flightResults = By.xpath("//div[contains(@class,'flightRow')]");
    public static final By flightResults = By.cssSelector("div.flight-results");
    
    
    //Error message
    public static By errorMsg = By.xpath("//p[contains(@class,'error')]");
    
    public static By sameFromToCities=By.xpath("//span[@data-cy=\"sameCityError\"]");
    public static By swapButton=By.xpath("//span[@class=\"fltSwipCircle\"]");
}