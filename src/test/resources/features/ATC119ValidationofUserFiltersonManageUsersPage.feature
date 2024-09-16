@Smoke  @ATC039-1 @UserFiltering @ManageUsersFilter  @Regression

Feature: ATC119  Validation of User filters on  Manage users Page

  Scenario: Verification User Filtering

    Given User will log in as US registered Payment Term user
    And User verify log in is successful
    Then User navigate to profile page
    And Click on Manage user tab
    And Verify the Company Administrator filters
    And Verify the Company Employee filters
    And Verify the Full Access filters
    And Verify the No Ordering With Limited Pricing filters
    And Verify the No Ordering Or Pricing filters
    And Verify the No Ordering With Pricing filters
    And Verify the Homeowner shared Diagnostics DHR Notification filters
    And Verify multiple filters
    And Verify Tool tip message of the filters


