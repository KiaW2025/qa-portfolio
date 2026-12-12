Feature: Login Functionality
  As a registered MySLT user
  I want to login to the portal
  So that I can access my account services

  Background:
    Given I am on the MySLT login page

  Scenario: Successful login with valid credentials
    When I enter valid username and password
    And I click the login button
    Then I should see the dashboard page
    And I should see my account information

  Scenario: Login with invalid credentials
    When I enter invalid username and password
    And I click the login button
    Then I should see an error message
    And I should remain on the login page

  Scenario: Login with empty username
    When I leave username empty and enter password
    And I click the login button
    Then I should see a validation error for username

  Scenario: Login with empty password
    When I enter username and leave password empty
    And I click the login button
    Then I should see a validation error for password