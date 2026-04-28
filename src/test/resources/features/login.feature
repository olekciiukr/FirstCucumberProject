Feature: Login

  Scenario: Success login
    Given User launches Chrome browser
    When User opens ilcarro HomePage
    And User clicks on Login link
    And User enters correct data
    And User clicks on Yalla button

    Then User verifies success message is displayed
    And User close browser