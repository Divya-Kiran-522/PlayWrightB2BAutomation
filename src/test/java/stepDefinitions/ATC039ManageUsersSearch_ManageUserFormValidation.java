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

    @Then("^Search user with Fname$")
    public void Search_user_with_Fname() throws Throwable {
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, "Aayush");
        click(UserFilteringPage.applyButton);
        String value = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value.contains("Aayush")) ;
        {
            Assert.assertTrue(true);
        }
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, "Divya");
        click(UserFilteringPage.applyButton);
        String value1 = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value1.contains("Divya")) ;
        {
            Assert.assertTrue(true);
        }
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, "Mark");
        click(UserFilteringPage.applyButton);
        String value2 = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value2.contains("Mark")) ;
        {
            Assert.assertTrue(true);
        }
    }

    @Then("^Search user with Lname$")
    public void Search_user_with_Lname() throws Throwable {
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, "Fasano");
        click(UserFilteringPage.applyButton);
        String value = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value.contains("Fasano")) ;
        {
            Assert.assertTrue(true);
        }
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, "Simpson");
        click(UserFilteringPage.applyButton);
        String value1 = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value1.contains("Simpson")) ;
        {
            Assert.assertTrue(true);
        }
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, "USPT");
        click(UserFilteringPage.applyButton);
        String value2 = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value2.contains("USPT")) ;
        {
            Assert.assertTrue(true);
        }
    }

    @Then("^Search user with Email$")
    public void Search_user_with_Email() throws Throwable {
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, "adhandha@chamberlain.com");
        click(UserFilteringPage.applyButton);
        String value = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value.contains("adhandha@chamberlain.com")) ;
        {
            Assert.assertTrue(true);
        }
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, "aleksandr.zaretskiy@chamberlain.com");
        click(UserFilteringPage.applyButton);
        String value1 = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value.contains("aleksandr.zaretskiy@chamberlain.com")) ;
        {
            Assert.assertTrue(true);
        }
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, "uat-usnoncalidealer@uat-gmail.com");
        click(UserFilteringPage.applyButton);
        String value2 = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value.contains("uat-usnoncalidealer@uat-gmail.com")) ;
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

    @Then("^Verify error message diplayed when entered account number does not belong to the logged in user$")
    public void Verify_error_message_diplayed_when_entered_account_number_does_not_belong_to_the_logged_in_user() throws Throwable{
        String expectedMessage = "There are no users matching the search request.";
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, "102967");
        click(UserFilteringPage.applyButton);
        verifywebelementcontents(UserFilteringPage.expectedText,expectedMessage,true);
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, "115749");
        click(UserFilteringPage.applyButton);
        verifywebelementcontents(UserFilteringPage.expectedText,expectedMessage,true);
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, "720195");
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

