@Smoke  @ATC118 @UserFiltering @ManageUsersSearch @Regression @ManageUsersFilter
Feature: ATC118 Verification User Filtering on Manage user Form Validation

  Scenario: Verification User Filtering

    Given User will log in as US registered Payment Term user
    And User verify log in is successful
    Then User navigate to profile page
    And Click on Manage user tab
    And Search user and verify no result applied without hitting Apply button "Aayush"
    And Search user with Fname
    And Search user with Lname
    And Search user with Email
    And Search user with account number
    And Verify error message diplayed when entered account number does not belong to the logged in user
    And Verify Filters and Filters value









