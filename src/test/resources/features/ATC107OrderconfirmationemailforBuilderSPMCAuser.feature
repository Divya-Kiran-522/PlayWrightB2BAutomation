@Regression @EmailValidation @ATC107 @BuilderSPM
Feature: ATC107 Validating order confirmation email and OrderHistory for BuilderSPM CA registered Payment terms user

  Scenario: Validating order confirmation email for BuilderSPM CA registered Payment terms user

    Given User will log in as SPM CA registered user
    And User verify log in is successful
    And User will clear cart if there are any products present
    When User navigates to PDP page of product "84602MC"
    Then User selects Special Contract on GDO product
    Then User selects rails on GDO product
    And User clicks on Add to Cart CTA for Rails product
    And User clicks on Checkout button on Add to Cart Popup
    And User Validates SPM Rails Product on cart page
    When User click on Checkout button in cart page
    Then User Navigates to Checkout page
    And I will select ship to delivery address
    And User will select shipping method
    And User will Click on shipping delivery Save button
    Then User will fill details in review order section
    And click on place order
    Then User will be redirected to order confirmation page
    And user naviagates to mailinator website
    And navigates to user inbox "automationuserbuilderspmca"
    And verifies email receipt and navigate to mail body
    And verifies web elements in email confirmation body

  Scenario: Validating order history page and order details page
    Given User clicks on Order Status link in Homepage
    And Verify page by URL "my-account/orders"
    And Verify Page by title "LiftMaster Partner Portal"
    And Verfies order history heading
    And verifies PO number search box
    And Verifies order total count
    And verifies sorting toggle button
    And verifies show more link in order history page
    And Verify Order card elements
