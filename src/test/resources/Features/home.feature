Feature: Home Page Verification
  Scenario: Verify home page title,URL,Logo,SearchBox, and shop content
    Given user is on the home page
    When user verifies the home page title,
  And URL
  And Logo
  And SearchBox
  And shop content

    Then the home page title,URL,Logo,SearchBox, and shop content should be verified successfully