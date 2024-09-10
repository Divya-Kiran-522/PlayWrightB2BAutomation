@Smoke  @ATC039 @UserFiltering @Regression @ManageUsersFilter
Feature: ATC039 Validating Manage user Page

  Scenario: Validating Manage user Page

    Given User will log in as US registered Payment Term user
    And User verify log in is successful
    Then User navigate to profile page
    And Click on Manage user tab
    And Verify Title of the page should be "Manage Users"
    And Verify number of records displayed correctly
    And Verify Active and InActiveTab "Active" and "Inactive"
    Then Verify Search and Apply button are places below total number of records
    And Verify all the users registered under the same account as the logged in user
    And Verify Column names
    And Verify details of users
    And Verify total records on first Page
    And Verify ShowMore shows more records when clicked
    And Verify Records are sorted
    And Verify displayed message when no user available "There are no users matching the search request."

