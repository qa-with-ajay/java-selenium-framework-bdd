@RunFeature
Feature: Login functionality for Rahul Shetty Academy

  Scenario: Successful login with valid credentials
    Given I am on the login page
    When I enter valid username and password
    And I click on the login button
    Then I should be redirected to the dashboard

  Scenario: Login attempt with invalid credentials
    Given I am on the login page
    When I enter invalid username and password
    And I click on the login button
    Then I should see an error message

  Scenario: Login attempt with empty fields
    Given I am on the login page
    When I leave username and password fields empty
    And I click on the login button
    Then I should see a validation message
