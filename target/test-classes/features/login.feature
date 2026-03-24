Feature: OrangeHRM Login

  Scenario: Login with valid credentials
    Given User is on login page
    When User enters valid credentials
    Then User should see dashboard
