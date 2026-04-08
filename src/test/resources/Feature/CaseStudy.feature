Feature: Verify Haircut module from UrbanClap

  #Author - Ved
  Scenario: Scrolldown to haircut option from home page
  Given UrbanClap URL is open
  Then Scrolldown to haircut option
  
  Scenario: Close popup and addToCart and view cart
  Then click on close button of popup
  And click add
  
  Scenario: Checkout
  Given when cart is opend
    Then I should be able to select a time slot
    And I should be able to view the charges breakup
    And I should be able to select a payment method
  
  