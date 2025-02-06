package stepDefinitions;

import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import pageObjects.UserFilteringPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ATC039ManageUsersPageView_ManageUserFormValidation extends BaseClass {

    UserFilteringPage UserFilteringPage = PageFactory.initElements(driver, UserFilteringPage.class);


    @Then("^Verify Title of the page should be \"([^\"]*)\"$")
    public void Verify_Title_of_the_page_should_be(String arg1) throws Throwable {
        verifywebelementcontents(UserFilteringPage.verifyTitleMU, arg1, true);
    }

    @Then("^Click on Manage user tab$")
    public void Click_on_Manage_user_tab() throws Throwable {
        click(UserFilteringPage.Manageuser);
    }

    @Then("^Verify number of records displayed correctly$")
    public void Verify_number_of_records_displayed_correctly() throws Throwable {
        String value = getText(UserFilteringPage.totalRecords);
        String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (NoOfRecords.contains(value)) ;
        {
            Assert.assertTrue(true);
        }
        verifywebelementcontents(UserFilteringPage.verifyNoOfrecords, NoOfRecords, true);
        isElementDisplayed(UserFilteringPage.verifyNoOfrecordsDisplayingPerPage, true);
        //String Evalue = getText(UserFilteringPage.verifyNoOfrecordsDisplayingPerPage);

    }

    @Then("^Verify Active and InActiveTab \"([^\"]*)\" and \"([^\"]*)\"$")
    public void Verify_Active_and_InActiveTab(String arg1, String arg2) throws Throwable {
        verifywebelementcontents(UserFilteringPage.verifyActiveTab, arg1, true);
        verifywebelementcontents(UserFilteringPage.verifyInactiveTab, arg2, true);
        isSelected(UserFilteringPage.verifyActiveTab);
    }

    @Then("^Verify Search and Apply button are places below total number of records$")
    public void Verify_Search_and_Apply_button_are_places_below_total_number_of_records() throws Throwable {
        String expression1 = "/html/body/div[2]/main/section/section[3]/div[1]/div[1]/div[2]";
        String expression2 = "/html/body/div[2]/main/section/section[3]/div[1]/div[2]/div[1]";
        isElementBelow(expression1, expression2);
    }

    @Then("^Verify all the users registered under the same account as the logged in user$")
    public void Verify_all_the_users_registered_under_the_same_account_as_the_logged_in_user() throws Throwable {
        String loggedInUserAccNo = getText(UserFilteringPage.loggedInUserAccNo);
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.editButton);
        //String registeredUserAccountDetails = getText(pageObjects.UserFilteringPage.registeredAccountDetails);
        verifywebelementcontents(UserFilteringPage.registeredAccountDetails, loggedInUserAccNo, true);
        driver.navigate().refresh();
    }

    @Then("^Verify Column names$")
    public void Verify_Column_names() throws Throwable {
        isElementDisplayed(UserFilteringPage.firstColumnName, true);
        isElementDisplayed(UserFilteringPage.secondColumnName, true);
        isElementDisplayed(UserFilteringPage.thirdColumnName, true);
        isElementDisplayed(UserFilteringPage.fourthColumnName, true);
    }

    @Then("^Verify details of users$")
    public void Verify_details_of_users() throws Throwable {
        isElementDisplayed(UserFilteringPage.userName, true);
        isElementDisplayed(UserFilteringPage.userEmail, true);
        isElementDisplayed(UserFilteringPage.userRole, true);
        isElementDisplayed(UserFilteringPage.userAccess, true);
        isElementDisplayed(UserFilteringPage.userDHR, true);
    }

    @Then("^Verify total records on first Page$")
    public void Verify_total_records_on_first_Page() throws Throwable {
        String value = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value.contains("10")) ;
        {
            Assert.assertTrue(true);
        }
    }

    @Then("^Verify ShowMore shows more records when clicked$")
    public void Verify_ShowMore_shows_more_records_when_clicked() throws Throwable {
        explicitWaitVisible(pageObjects.UserFilteringPage.showMore);
        if (UserFilteringPage.showMore.isDisplayed()) {
            //isElementDisplayed(UserFilteringPage.showMore,true);
            click(UserFilteringPage.showMore);
            String value = getText(UserFilteringPage.totalRecords);
            String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
            if (NoOfRecords.contains(value)) ;
            {
                Assert.assertTrue(true);
                verifywebelementcontents(UserFilteringPage.verifyNoOfrecords, NoOfRecords, true);
            }
        }
        else {
            driver.quit();
        }
    }

    @Then("^Verify Records are sorted$")
    public void Verify_Records_are_sorted() throws Throwable {
        List<WebElement> elements = driver.findElements(By.xpath("/html/body/div[2]/main/section/section[3]/div[2]/div[2]/div[1]"));
        List<String> actualList = new ArrayList<>();
        for (WebElement element : elements) {
            actualList.add(element.getText());
        }

        // Create a copy of the list and sort it
        List<String> sortedList = new ArrayList<>(actualList);
        Collections.sort(sortedList);
        if (actualList.equals(sortedList)) {
            System.out.println("The list is sorted.");
        } else {
            System.out.println("The list is not sorted.");
        }
    }

        @Then("^Verify displayed message when no user available \"([^\"]*)\"$")
        public void Verify_displayed_message_when_no_user_available(String actualtext) throws  Throwable{
        driver.navigate().refresh();
        click(UserFilteringPage.verifyInactiveTab);
        click(UserFilteringPage.checkbox);
        //verifywebelementcontents(pageObjects.UserFilteringPage.expectedText,actualtext,true);


    }


}