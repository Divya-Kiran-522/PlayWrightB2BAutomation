@Regression @ATC104 @SPMCA @BuilderSPM @Failed
Feature:ATC104 Validation of Rails Product on PDPPage for CA User
  Scenario: Product Detail Page GDO with rails
    Given User will log in as SPM CA registered user
    And User verify log in is successful
    When User navigates to PDP page of product "87504R-267MC"
    Then User verifies BuilderSPM section for product with rails
    Then User Validates Rails Section for above product
    Then User scroll down for sticky navigation
    And User verifies sticky navigation headers for rails product
    And User clicks on Incentives program in sticky navigation
    And User clicks on description in sticky navigation
    And verifies web elements in description section
    And User clicks on specs and warranty in sticky navigation
    And verifies web elements in specs and warranty section
    And User clicks on resources in sticky navigation
    And verifies web elements in resources section
    And User clicks on parts in sticky navigation
    And verifies web elements in parts section