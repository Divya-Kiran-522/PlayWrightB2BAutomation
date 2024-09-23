@Smoke @Regression @ATC039-3 @UserFiltering @ManageUsersEditSingleUser
Feature: ATC122 Manage Users Edit Single User

  Scenario: Verification User Filtering

    Given User will log in as US registered Payment Term user
    And User verify log in is successful
    Then User navigate to profile page
    And Click on Manage user tab
    And Verify user roles can be change by clicking on Edit button
    And Verify access rights can be change by clicking on Edit button
    And Verify DHR notification can be change by clicking on Edit button
    And Verify current user display when clicked on Edit button
    And Verify Deactivate CTA display a confirm popup as displayed when clicking the deactivate link from the edit user tab
    And Verify user is deactivate when click on deactivate tab


