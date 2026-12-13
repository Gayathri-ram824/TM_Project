Feature: Registration page validation with different inputs
  Scenario Outline: Registration using multiple credentials
#  Scenario: Registration using valid and invalid credentials
    Given user is on the registration page.
When user enter registration credentials "<username>" , "<email>" , "<password>" and "<confirmpassword>"
    Then the user is registered successfully

    Examples:
      | username | email        | password | confirmpassword |
      | Abc      | aa@123       | aa@123   | aa@123          |
      | gayathri | gayathri@123 | jeke     | ioe             |
      | luna     | luna@123     | luna@123 | luna@123        |