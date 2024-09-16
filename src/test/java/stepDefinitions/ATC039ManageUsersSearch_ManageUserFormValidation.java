package stepDefinitions;

import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.support.PageFactory;
import pageObjects.UserFilteringPage;

public class ATC039ManageUsersSearch_ManageUserFormValidation extends BaseClass {

    UserFilteringPage UserFilteringPage = PageFactory.initElements(driver, UserFilteringPage.class);

    @Then("^Search user and verify no result applied without hitting Apply button \"([^\"]*)\"$")
    public void Search_user_and_verify_no_result_applied_without_hitting_Apply_button(String arg1) throws Throwable {
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, arg1);
        String value = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value.contains("10")) ;
        {
            Assert.assertTrue(true);
        }
    }

    @Then("^Search user with Fname \"([^\"]*)\"$")
    public void Search_user_with_Fname(String FirstName) throws Throwable {
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, FirstName);
        click(UserFilteringPage.applyButton);
        String value = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value.contains(FirstName)) ;
        {
            Assert.assertTrue(true);
        }
    }

    @Then("^Search user with Lname \"([^\"]*)\"$")
    public void Search_user_with_Lname(String LastName) throws Throwable {
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, LastName);
        click(UserFilteringPage.applyButton);
        String value = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value.contains(LastName)) ;
        {
            Assert.assertTrue(true);
        }
    }

    @Then("^Search user with Email \"([^\"]*)\"$")
    public void Search_user_with_Email(String Email) throws Throwable {
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, Email);
        click(UserFilteringPage.applyButton);
        String value = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value.contains(Email)) ;
        {
            Assert.assertTrue(true);
        }
    }

    @Then("^Search user with account number$")
    public void Search_user_with_account_number() throws Throwable {
        String loggedInUserAccNo = getText(UserFilteringPage.loggedInUserAccNo);
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.editButton);
        //String registeredUserAccountDetails = getText(pageObjects.UserFilteringPage.registeredAccountDetails);
        verifywebelementcontents(UserFilteringPage.registeredAccountDetails, loggedInUserAccNo, true);
        driver.navigate().refresh();
    }

    @Then("^Verify error message diplayed when entered account number does not belong to the logged in user \"([^\"]*)\"$")
    public void Verify_error_message_diplayed_when_entered_account_number_does_not_belong_to_the_logged_in_user(String accountNumber) throws Throwable{
        String expectedMessage = "There are no users matching the search request.";
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, accountNumber);
        click(UserFilteringPage.applyButton);
        verifywebelementcontents(UserFilteringPage.expectedText,expectedMessage,true);

    }

    @Then("^Verify Filters and Filters value$")
    public void Verify_Filters_and_Filters_value() throws Throwable{
        isElementDisplayed(UserFilteringPage.userRoleFilter,true);
        isElementDisplayed(UserFilteringPage.accessRightsFilter,true);
        isElementDisplayed(UserFilteringPage.featuresEnabledFilter,true);
        isElementDisplayed(UserFilteringPage.companyAdministratorFilterValue,true);
        isElementDisplayed(UserFilteringPage.companyEmployeeFilterValue,true);
        isElementDisplayed(UserFilteringPage.fullAccessFiltervalue,true);
        isElementDisplayed(UserFilteringPage.NoOrderingWithPricingFilterValue,true);
        isElementDisplayed(UserFilteringPage.NoOrderingOrPricingFilterValue,true);
        isElementDisplayed(UserFilteringPage.NoOrderingWithLimitedPricingFilterValue,true);
        isElementDisplayed(UserFilteringPage.homeownersharedDiagnosticsDHRNotificationFilterValue,true);


    }
}

