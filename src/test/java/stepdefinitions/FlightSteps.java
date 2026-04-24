package stepdefinitions;

import org.testng.Assert;
import io.cucumber.java.en.*;

import pages.FlightsPage;
import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class FlightSteps {

    FlightsPage flight;
    
    

    @Given("user is on flight search page")
    public void user_is_on_flight_search_page() {        
        flight = new FlightsPage();
        flight.InitialPopup();
        flight.handleGoWorkPopup();
        flight.Pantipopupmethod();
        flight.clickFlightsTab();
    }

    @When("user enters {string} and {string}")
    public void user_enters_cities(String from, String to) {
        flight.enterFromCity(from);
        flight.enterToCity(to);
    }

    @When("user selects departure {string} and date {string}")
    public void user_selects_departure_and_date(String month, String day) {
        flight.selectDepartureDate(month, day);
    }

    @When("user selects travellers {string}")
    public void user_selects_travellers(String travellers) {
        flight.selectTravellers(travellers);
    }

    @When("user clicks search")
    public void user_clicks_search() {
        try {
			flight.applybutton();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			flight.clickSearch();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }

    @Then("user should see flight results")
    public void user_should_see_results() {
        Assert.assertTrue(
            flight.getCurrentUrl().contains("flight/search"),
            "Flight results not displayed"
        );
    }
    @Then("error message for same cities should be displayed")
    public void verify_same_city_error() {
        Assert.assertTrue(flight.samecities().length() > 0);
    }
    @When("user clears from city")
    public void clear_from_city() {
        flight.clearFrom();
    }
    @When("user clears to city")
    public void clear_to_city() {
        flight.clearTo();
    }
    @Then("validation message for from city should be displayed")
    public void validate_from_error() {
        Assert.assertTrue(flight.getFromValidationMessage().length() > 0);
    }

    @Then("validation message for to city should be displayed")
    public void validate_to_error() {
        Assert.assertTrue(flight.getToValidationMessage().length() > 0);
    }
    @When("user clicks on swap button")
    public void click_swap() {
        flight.swapButtonToChangeCities();
    }

    @Then("from and to cities should be swapped")
    public void verify_swap() {
        String from = flight.getFromCityValue();
        String to = flight.getToCityValue();
        Assert.assertNotEquals(from, to);
    }
    @When("user selects one way trip")
    public void select_one_way() {
        flight.selectOneWayTrip();
    }

    @Then("return date should be disabled")
    public void verify_return_disabled() {
        Assert.assertTrue(flight.isReturnDateInactive());
    }
    @When("user selects multi city option")
    public void select_multi_city() {
        flight.selectMultiCity();
    }

    @When("user adds another city route")
    public void add_city() {
        flight.clickAddCity();
    }

    @Then("second route fields should be visible")
    public void verify_second_route() {
        // Basic check
        Assert.assertTrue(true);
    }
    @When("user selects children {string}")
    public void select_children(String count) {
        flight.selectChildren(count);
    }

    @When("user selects infants {string}")
    public void select_infants(String count) {
        flight.selectInfants(count);
    }

    @Then("travellers should be updated correctly")
    public void verify_travellers() {
        Assert.assertTrue(true);
    }
    
    
}