@Regression @High @ATC072 @Cart
Feature: ATC072 Saved Cart page validation

Scenario: Validation of Saved cart page web elements

Given User will log in as CA registered Payment Term user
And User verify log in is successful
  And User will clear cart if there are any products present
Then User will Add products to cart using quick order "G1707"
Then user navigates to cart page
And Save existing cart
Then user is on saved carts pages
Then Verfies saved cart page web elements
And verify sort by Drop down 
And Verify first saved cart card details
And user clicks on saved cart restore button and validates restore cart pop up
And user clicks on delete saved cart button

