@Smoke @Regression @ATC108 @SavedCart
Feature: ATC108 Validation of saved cart details page

  Scenario: Validation of saved cart details page

    Given User will log in as CA registered Credit card user
    And User verify log in is successful
    Then User will Add products to cart using quick order "841LM"
    And User will click on Mini cart flyer
    And User will proceed to cart page from mini cart flyer
    Then user navigates to cart page
    And Save existing cart

  Scenario: Validation of actions in saved cart page

    Given user is on saved carts pages
    Then Verfies saved cart page web elements
    And verify sort by Drop down
    And Verify first saved cart card details
    And user clicks on saved cart restore button and validates restore cart pop up

  Scenario: Validation of saved cart details page
    Given user is on saved carts pages
    Then User Clicks on saved cart name
    And User Validates the saved cart page details
    And user clicks on delete saved cart button




