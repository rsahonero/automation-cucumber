@regression
Feature: Login

  Scenario: Login access
    Given The user accesses the Automation Exercise page
    When The user enters the username
    And The user enters the password
    Then I should see the "Logged in as " of the logged-in user