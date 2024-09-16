@Regression @ATC103 @SPMOrder @BuilderSPM
Feature: ATC103 Order Processing For SPM Products without Rails and Accessories
  #Scenario: Product Detail Page GDO without rails adding to cart.
    #Given User will log in as SPM US registered user
    #And User verify log in is successful
    #And User will clear cart if there are any products present
    #When User navigates to PDP page of SPM product "G893LMMC"
    #Then User selects Special Contract on GDO product
    #And User clicks on Add to Cart CTA
    #And User clicks on Checkout button on Add to Cart Popup
    ##And User Validates SPM Product on cart page


  Scenario: Product Detail Page SPM Product accessories adding to cart.
    Given User will log in as SPM US registered user
    And User verify log in is successful
    When User navigates to PDP page of product "87802MC"
    Then User selects Rails Special Contract on GDO product
    Then User selects rails on GDO product
    And User clicks on Add to Cart CTA for Rails product
    And User clicks on Checkout button on Add to Cart Popup
    And User Validates SPMRails Product on cart page
    Then User Navigates to Checkout page
    And I will select ship to delivery address
    And User will select shipping method
    And User will Click on shipping delivery Save button
    Then User will fill details in review order section
    And click on place order
    Then User will be redirected to order confirmation page