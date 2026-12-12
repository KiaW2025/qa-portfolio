Feature: Bill Management
  As a MySLT user
  I want to view my bills
  So that I can track my monthly charges

  Background:
    Given I am logged into MySLT portal

  Scenario: View current bill
    When I open the "Bill" section
    Then I should see my current bill amount
    And I should see the billing period

  Scenario: View bill summary
    When I open the "Bill" section
    Then I should see a summary of charges

  Scenario: View bill history
    When I open the "Bill" section
    And I go to Bill History
    Then I should see a list of previous bills
    And I should see bill amounts for each month

  Scenario: View bill payment options
    When I open the "Bill" section
    And I go to payment options
    Then I should be on the Bill Methods tab
