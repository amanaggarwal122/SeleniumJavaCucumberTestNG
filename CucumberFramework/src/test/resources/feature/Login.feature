Feature: Login functionalit

  Scenario: Successful login with valid credentials
    Given user is on login page
    When user enters valid username and password
    And clicks on login button
    Then user should be navigated to the dashboard