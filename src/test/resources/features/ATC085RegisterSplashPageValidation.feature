@Regression @High @ATC085 @Registration
Feature: ATC085 Register spalsh Page validation

Scenario: Validation of web elements in Partner registration Page

Given User is on Login Page
Then Clicks on sign up now Link
And Verify web elements in Registration Page
  And user fills all mandatory fields in partner registration page
And Verify header and footer is displayed in login page
