@US04
 Feature: Card

  Background: Go to login page
    Given user goes to loginpage


  @US04_01AddingToCart
  Scenario: User can add product to card
    When enter email "customer@novatechacademy.com"
    And enter password "Password.12345"
    Then click on login button
    Then select product "Laptop"
    Then add product "Laptop" to card
    And close browser

  @US04_02RemovingFromCart
    Scenario: User can remove product from card
    When enter email "customer@novatechacademy.com"
    And enter password "Password.12345"
    Then click on login button
    Then click on shopping cart icon
    And remove product "Laptop" from card
    And close browser



