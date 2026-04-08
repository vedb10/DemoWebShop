Feature: This feature will test Login functionality

  #Author - Ved
  Scenario: Enter valid email and password
    Given Open URL
    When user enters "johndoe99@gmail.com" and "Password"
    Then click login button

  Scenario: Adding item to cart
    When user clicks on particular section redirect to that section
    Then Click on Add To Cart

  Scenario: Checkout from cart
    When user Clicks terms of service
    Then Click on checkout
