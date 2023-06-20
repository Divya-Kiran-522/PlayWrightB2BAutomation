@Regression @ESTShipDate @ATC111
Feature: ATC111 Validate Estimated ship date for CA single ship to user
  Scenario: Validate Delivery option toggle on Cart page
    Given User will log in as Single Ship to CA registered Payment Term user
    And User verify log in is successful
    And User will clear cart if there are any products present
    Then User will Add products to cart using quick order "001A4811"
    And User will navigate to PDP page of product "p/8500WMC"
    And User will Add product to cart from PDP page
    And User will click on Mini cart flyer
    And User will proceed to cart page from mini cart flyer

  Scenario: Verify Cart page with Single shipto locatons
    Given User is on cart page
    Then User Validates Estimated ship to message on cart page
    Then User Validates Estimated ship to on cart page
    And User click on Checkout button in cart page
    Then User Navigates to Checkout page

  Scenario: Verify Estimated Ship Date is displayed on Checkout page
    Given User is on Checkout page
    And I will select ship to delivery address
    And User will select shipping method
    And User will Click on shipping delivery Save button
    Then User will fill details in review order section
    And User Validates Estimated ship to date in Review order section
    And click on place order

  Scenario: Verify Estimated Ship Date is displayed on order Confirmation page
    Given User is on Order Confirmation page
    And User will be redirected to order confirmation page
    And User Validates Estimated ship to date on order confirmation page

  Scenario: Verify Layout changes on Order details Page
    Given User is on Order details page
    And User validates all elements in order details page
    And User Validates Estimated ship to date in order details page
