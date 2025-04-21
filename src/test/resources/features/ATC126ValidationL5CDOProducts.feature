@High @PDP @ATC126 @CDO @Regression
Feature: ATC126 Validation of L5 CDO Products PDP page config and Save Template

  Scenario: Verification of L5 CDO Products H Family, T Family, J Family
    Given User will log in as US registered Payment Term user
    And User verify log in is successful
    And User will clear cart if there are any products present
    And User will navigate to PDP page of product "p/H"
    Then user verifies web elements in CDO PDP page
    And User will configure H Product in CDO PDP page
    And Click on Save template in CDO PDP page
    And Save H Product template form and click on Save
    And verify success toast message in CDO PDP Page
    And User will navigate to PDP page of product "p/T"
    Then Configure T product section of CDO PDP Page
    And Click on Save template in CDO PDP page
    And Save T Product template form and click on Save
    And verify success toast message in CDO PDP Page
    And User will navigate to PDP page of product "p/J"
    Then Configure J product section of CDO PDP Page
    And Click on Save template in CDO PDP page
    And Save J Product template form and click on Save
    And verify success toast message in CDO PDP Page