Feature: Checkout Process
  Scenario: Checkout with valid credentials
    Given user is on the checkout page
    When user enters valid checkout credentials
    Then the checkout process should be completed successfully