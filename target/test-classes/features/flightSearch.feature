Feature: Flight Search Functionality

  # 1. Valid Search
  Scenario: Search flight with valid data
    Given user is on flight search page
    When user enters "PNQ" and "DEL"
    When user selects departure "June 2026" and date "15"
    And user selects travellers "2"
    And user clicks search
    Then user should see flight results   


  # 2. Same From and To City
  Scenario: Search with same cities
    Given user is on flight search page
    When user enters "PNQ" and "PNQ"
    And user clicks search
    Then error message for same cities should be displayed

  # 3. Blank From City
  Scenario: Search with blank from city
    Given user is on flight search page
    When user clears from city
    And user enters "" and "DEL"
    And user clicks search
    Then validation message for from city should be displayed

  # 4. Blank To City
  Scenario: Search with blank to city
    Given user is on flight search page
    When user enters "PNQ" and ""
    And user clears to city
    And user clicks search
    Then validation message for to city should be displayed

  # 5. Swap Cities
  Scenario: Swap source and destination cities
    Given user is on flight search page
    When user enters "PNQ" and "DEL"
    And user clicks on swap button
    Then from and to cities should be swapped

  # 6. One Way Trip
  Scenario: Search one way trip
    Given user is on flight search page
    When user selects one way trip
    Then return date should be disabled

  # 7. Multi City Trip
  Scenario: Search multi city trip
    Given user is on flight search page
    When user selects multi city option
    And user adds another city route
    Then second route fields should be visible

  # 8. Travellers Selection
  Scenario: Select adults children and infants
    Given user is on flight search page
    When user selects travellers "2"
    And user selects children "1"
    And user selects infants "1"
    Then travellers should be updated correctly