@US03
Feature: Logout

  Background: Go to login page
    Given user goes to loginpage


  @US03_01Happy
  Scenario: User can logout
    When enter email "customer@novatechacademy.com"
    And enter password "Password.12345"
    Then click on login button
    Then click userIcon button
    Then click on logout button
    And close browser
