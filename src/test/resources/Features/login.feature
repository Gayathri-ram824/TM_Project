Feature: Login page validation


  Scenario Outline: verify login pge with different  credentials
    Given user is on login page
    When user enter "<username>" username and "<password>" password
    Then  user should see "<result>"
    Examples:
      | username     | password | result              |
      | gayathri824ram@gmail.com | Gayathri@123     | valid credentials   |
      | abc          | efg      | Invalid credentials |
      | mm           | jj       | Invalid credentials |




