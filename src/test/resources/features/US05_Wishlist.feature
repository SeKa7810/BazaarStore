@US05
Feature: Wishlist

  Background: Go to login page
    Given user goes to loginpage


  @US05_01ConfirmCard
  Scenario: User can confirm card
    When enter email "customer@novatechacademy.com"
    And enter password "Password.12345"
    Then click on login button
    Then select product as "Jeans"
    Then add product as "Jeans" to card
    Then click on shopping cart icon
    Then click on view cart icon
    Then click confirm card button
    Then click on ok button
    And close browser

  @US05_02AddProductToWishList
  Scenario: User can add product to wish list
    When enter email "customer@novatechacademy.com"
    And enter password "Password.12345"
    Then click on login button
    Then select product as "Jeans"
    Then click on product "Jeans" favorite icons button
    And close browser

  @US05_03RemoveProductToWishList
  Scenario: User can remove product to wish list
    When enter email "customer@novatechacademy.com"
    And enter password "Password.12345"
    Then click on login button
    Then click on my favorites button
    Then click on remove favorite button
    And close browser


