Feature: Voice Navigation
  As a MySLT user
  I want to open the voice page
  So that I can verify voice navigation

  Background:
    Given I am logged into MySLT portal

  Scenario: Open voice page
    When I open the "Voice" section
    Then I should be on the "/voice" page
