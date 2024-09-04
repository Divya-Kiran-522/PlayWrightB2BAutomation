@Smoke @Regression @ATC039-1 @UserFiltering @ManageUsersFilter
Feature: ATC039 Manage user Form Validation

  Scenario: Verification User Filtering

    Given User will log in as US registered Payment Term user
    And User verify log in is successful
    Then User navigate to profile page
    And Click on Manage user tab
    #And Verify the Company Administrator filters
    #And Verify the Company Employee filters
    #And Verify the Full Access filters
    #And Verify the No Ordering With Limited Pricing filters
    #And Verify the No Ordering Or Pricing filters
    #And Verify the No Ordering With Pricing filters
    #And Verify the Homeowner shared Diagnostics DHR Notification filters
    #And Verify multiple filters
    And Verify Tool tip message of the filters


