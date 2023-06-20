@High  @ATC109
Feature: ATC109 Validating Estimated ship to date

  Scenario: Enable Estimate ship to flag from backofiice
    Given User will navigate to SAP Backoffice
    Then User will log in to SAP Backoffice as admin
    And Users clicks on Admin Property
    And user search for admin property "est"
    And user validates the value
    And user will logout from the backoffice


  Scenario: If Value is true validate the cart page with Single ship to user
    Given User will log in as single ship to registered user
    And User verify log in is successful
    And User will clear cart if there are any products present
    And User will navigate to PDP page of product "p/041-0031"
    And User will Add product to cart from PDP page
    And User will click on Mini cart flyer
    And User will proceed to cart page from mini cart flyer
    And User Validates Estimated ship to message on cart page

  Scenario: If Value is true validate the cart page with multiple ship to users
    Given User will log in as multiple shipt to registered user
    And User verify log in is successful
    And User will clear cart if there are any products present
    And User will navigate to PDP page of product "p/041-0031"
    And User will Add product to cart from PDP page
    And User will click on Mini cart flyer
    And User will proceed to cart page from mini cart flyer
    And User Validates Estimated ship to on cart page


