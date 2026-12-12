Feature: Promotion Navigation
  As a MySLT user
  I want to open the promotions page
  So that I can verify promotions navigation

  Background:
    Given I am logged into MySLT portal

  Scenario: Open promotions page
    When I open the "Promotion" section
    Then I should be on the "/promotion" page
