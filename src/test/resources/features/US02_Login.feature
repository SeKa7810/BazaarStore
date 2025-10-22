@US02
Feature: Login

  Background: Go to login page
    Given user goes to loginpage

    @US02_01Happy
  Scenario: User can login with an registered account
    When enter email "customer@novatechacademy.com"
    And enter password "Password.12345"
    Then click on login button
    And close browser

  @US02_02InvalidEmail
  Scenario: User can not create an account with invalid email
    When enter invalid email "david.wilson"
    And enter password "Wilson@22"
    And click on login button
    Then assert that error message contains "invalid email address"
    And close browser

  @US02_03LoginWithBlankFields
  Scenario: User can not login with blank fields
    When enter email ""
    And enter password ""
    And click on login button
    Then assert that error message contains "Please fill in this field"
    And close browser






