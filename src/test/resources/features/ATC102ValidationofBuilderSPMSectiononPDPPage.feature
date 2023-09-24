@Regression @ATC102 @SPM @BuilderSPM
Feature: ATC102 Validation of BuilderSPM Section on PDP Page
  Scenario: Product Detail Page GDO without rails
    Given User will log in as SPM US registered user
    And User verify log in is successful
    When User navigates to PDP page of product "G893MAXMC"
    Then User verifies BuilderSPM section for product
    Then User scroll down for sticky navigation
    And User verifies sticky navigation headers
    ##And User clicks on Incentives program in sticky navigation
    And User clicks on description in sticky navigation
    And verifies web elements in description section
    And User clicks on specs and warranty in sticky navigation
    And verifies web elements in specs and warranty section
    And User clicks on resources in sticky navigation
    And verifies web elements in resources section
    And User clicks on parts in sticky navigation
    And verifies web elements in parts section
    And User clicks on You may also like in sticky navigation
    And verifies web elements in You may also like section