@tag
Feature: Orange HRM Login

  @tag1
  Scenario Outline: Open Orange HRM and login
    Given I open the Orange HRM website
    When I enter username 
    And I enter password 
    Then I verify that the login is successful or not

