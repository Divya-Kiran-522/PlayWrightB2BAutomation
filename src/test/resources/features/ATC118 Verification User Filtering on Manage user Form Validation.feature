@Smoke  @ATC118 @UserFiltering @ManageUsersSearch @Regression @ManageUsersFilter
Feature: ATC118 Verification User Filtering on Manage user Form Validation

  Scenario Outline: Verification User Filtering

    Given User will log in as US registered Payment Term user
    And User verify log in is successful
    Then User navigate to profile page
    And Click on Manage user tab
    And Search user and verify no result applied without hitting Apply button "Aayush"
    And Search user with Fname "<Fname>"
    And Search user with Lname "<Lname>"
    And Search user with Email "<Email>"
    And Search user with account number
    And Verify error message diplayed when entered account number does not belong to the logged in user "<AccountNumber>"
    And Verify Filters and Filters value

    Examples:
              |Fname     |Lname  |Email                               |AccountNumber|
              |Aayush    |Fasano |adhandha@chamberlain.com            |102967       |
              |Divya     |Pingle |aleksandr.zaretskiy@chamberlain.com |117071       |
              |Mark      |Simpson|manualdemotest@mailinator.com       |115749       |
              |Ravi      |TEJA   |ravi.teja@chamberlain.com           |128899       |
              |Test      |PROD   |uat-usnoncalidealer@uat-gmail.com   |720195       |
              |Automation|USPT   |uat-spectreartist@uat-gmail.com     |120762       |







