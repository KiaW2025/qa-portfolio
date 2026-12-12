Feature: Complaint Navigation
  As a MySLT user
  I want to open the complaints page
  So that I can verify complaints navigation

  Background:
    Given I am logged into MySLT portal

  Scenario: Open complaints page
    When I open the "Complaints" section
    Then I should be on the "/complaints" page
