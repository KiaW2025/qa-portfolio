Feature: PEOTV Navigation
  As a MySLT user
  I want to open the PEOTV page
  So that I can verify PEOTV navigation

  Background:
    Given I am logged into MySLT portal

  Scenario: Open PEOTV page
    When I open the "PEOTV" section
    Then I should be on the "/peoTV" page
