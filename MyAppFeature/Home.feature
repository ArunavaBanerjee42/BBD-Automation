Feature: Submit form on Home Page

  Scenario: User submits the form successfully
    Given User is on the Home page
    When User scrolls to the form
    And User enters name 
    And User enters email 
    And User clicks on the submit button
    Then User should see the confirmation title
