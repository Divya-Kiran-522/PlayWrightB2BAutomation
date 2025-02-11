@Regression @High @ATC071 @Cart @Failed
Feature: ATC071 Cart page validations for a CDO product

Scenario: Validation of Cart Page web elements for a CDO product

Given User will log in as US registered Payment Term user
And User verify log in is successful
And User will clear cart if there are any products present
  And User will navigate to PDP page of product "p/H"
  And User will select options from install step in CDO PDP page
  And User will Add product to cart from CDO PDP page
  And Click on CheckoutCTA on Pop Up

Scenario: Validation of Cart Page for product H

Given user navigates to cart page
Then Verifies CDO product details in cart page
And verifies product link navigation of CDO product to PDP page in cart
Then user navigates to cart page
