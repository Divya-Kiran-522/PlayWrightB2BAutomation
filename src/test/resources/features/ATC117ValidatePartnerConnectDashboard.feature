@Regression @Dashboard @ATC117 @Failed
Feature: ATC117 Validation of Partner Connect Dashboard page

  Scenario: Verification of web elements in Partner Connect Dashboard Page

    Given User will log in as Partner Connect Dashboard Term user
    And User verify log in is successful
    Then User navigates to Dashboard page
    Then user verifies web elements of Dashboard Page
    Then User validateds Residential Dashboard webelements
    And User clicks on Commercial Darshboard
    Then User validateds Commercial Dashboard webelements
    And User clicks on Rebate Achievement Dashboard
    Then User validateds Rebate Achievement Dashboard webelements

  Scenario: Verification of web elements in Free Freight Dashboard Page
    Given User will log in as Free Freight Dashboard Term user
    And User verify log in is successful
    Then User navigates to Free Freight page
    Then user verifies web elements of Free Freight Page

  Scenario: Verification of web elements in Volume Discount Dashboard Page
    Given User will log in as Volume Discount Dashboard Term user
    And User verify log in is successful
    Then User navigates to Volume Discount page
    Then user verifies web elements of Volume Discount Page

  Scenario: Verification of web elements in Myq Rewards Dashboard Page
    Given User will log in as Myq Rewards Dashboard Term user
    And User verify log in is successful
    Then User navigates to Myq Rewards page
    Then user verifies web elements of Myq Rewards Page