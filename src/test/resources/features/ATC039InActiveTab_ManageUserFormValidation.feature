@Smoke @Regression @ATC039-4 @UserFiltering @inActiveTab
Feature: ATC039 Manage user Form Validation

  Scenario: Verification User Filtering

    Given User will log in as US registered Payment Term user
    And User verify log in is successful
    Then User navigate to profile page
    And Click on Manage user tab
    And Verify InActive tab is accessible
    And Verify Filters and Filters value
    And Verify menu under the ellipses is Edit and Activate
    And Clicking Activate display the same confirmation popup as displayed when clicking the activate link from the edit user tab
    And Verify Switching tabs should reset the view completely

