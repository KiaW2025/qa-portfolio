Feature: Mobile Navigation
  As a MySLT user
  I want to open the mobile page
  So that I can verify mobile navigation

  Background:
    Given I am logged into MySLT portal

  Scenario: Open mobile page
    When I open the "Mobile" section
    Then I should be on the "/mobile" page
