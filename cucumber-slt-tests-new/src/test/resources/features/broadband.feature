Feature: Broadband Management
  As a MySLT user
  I want to manage my broadband services
  So that I can monitor and control my internet connection

  Background:
    Given I am logged into MySLT portal

  Scenario: View broadband plan details
    When I open the "Broadband" section
    Then I should see my broadband plan name
    And I should see my broadband speed
    And I should see my monthly data allowance

  Scenario: Open broadband daily usage page
    When I open the "Broadband" section
    And I go to Broadband usage page
    Then I should be on the "/boardBand/dailyUsage" page

  Scenario: View broadband purchase history
    When I open the "Broadband" section
    And I go to Broadband billing history
    Then I should see broadband purchase history

  Scenario: Check broadband connection status
    When I open the "Broadband" section
    Then I should see the connection is active
