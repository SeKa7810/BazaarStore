@US01
  Feature: Registration

    Background: Go to login page and click on signup
      Given user goes to loginpage
      When click on sign up


      @US01Happy
  Scenario: User can create an account with valid information
        When enter email "Faker"
        And enter name "John Doe"
        And enter password "Password.123"
        And enter password confirmation "Password.123"
        Then click on signUpButton
        And assert that the user create vie API
        And close browser

    @US01WithoutName
    Scenario: User can not create an account without name
      When enter email "Faker"
      And enter name ""
      And enter password "Password.123"
      And enter password confirmation "Password.123"
      And click on signUpButton
      Then assert that error message contains "name"
      And close browser

    @US01EmailWithoutAt
    Scenario: User can not create an account with invalid email
      When enter invalid email "john.gmail.com"
      And enter name "John Doe"
      And enter password "Password.123"
      And enter password confirmation "Password.123"
      And click on signUpButton
      Then assert that error message contains "invalid email address"
      And close browser












