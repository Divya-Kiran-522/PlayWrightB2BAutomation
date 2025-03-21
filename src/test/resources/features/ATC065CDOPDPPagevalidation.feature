@Regression @High @PDP @ATC065 @Failed @CDO
Feature: ATC065 Validation of CDO PDP page

Scenario: Verification of web elements in CDO PDP Page

Given User will log in as US registered Payment Term user
And User verify log in is successful
  And User will navigate to PDP page of product "p/H"
Then user verifies web elements in CDO PDP page
  And User will select options from install step in CDO PDP page
  And User will Add product to cart from CDO PDP page
  And Click on CheckoutCTA on Pop Up