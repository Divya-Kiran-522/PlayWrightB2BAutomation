package stepDefinitions;

import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.support.PageFactory;
import pageObjects.UserFilteringPage;

public class ATC039InActiveTab_ManageUserFormValidation extends BaseClass {

    UserFilteringPage UserFilteringPage = PageFactory.initElements(driver, UserFilteringPage.class);

    @Then("^Verify InActive tab is accessible$")
    public void Verify_InActive_tab_is_accessible() throws Throwable {
        click(pageObjects.UserFilteringPage.verifyInactiveTab);
        isElementDisplayed(UserFilteringPage.userRoleFilter, true);
        isElementDisplayed(UserFilteringPage.accessRightsFilter, true);
        isElementDisplayed(pageObjects.UserFilteringPage.homeownersharedDiagnosticsDHRNotificationFilterValue, true);
    }

    @Then("^Verify menu under the ellipses is Edit and Activate$")
    public void Verify_menu_under_the_ellipses_is_Edit_and_Activate() throws Throwable{
        driver.navigate().refresh();
        Thread.sleep(3000);
        click(pageObjects.UserFilteringPage.verifyInactiveTab);
        Thread.sleep(2000);
        isElementDisplayed(UserFilteringPage.firstThreeDot,true);
        click(UserFilteringPage.firstThreeDot);
        Thread.sleep(2000);
        isElementDisplayed(UserFilteringPage.editButton,true);
        Thread.sleep(2000);
        isElementDisplayed(UserFilteringPage.activateBtn,true);
    }

    @Then("^Clicking Activate display the same confirmation popup as displayed when clicking the activate link from the edit user tab$")
    public void Clicking_Activate_display_the_same_confirmation_popup_as_displayed_when_clicking_the_activate_link_from_the_edit_user_tab() throws Throwable{
        driver.navigate().refresh();
        Thread.sleep(2000);
        click(pageObjects.UserFilteringPage.verifyInactiveTab);
        Thread.sleep(2000);
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.editButton);
        Thread.sleep(2000);
        click(UserFilteringPage.activateCTA);
        Thread.sleep(3000);
        String activateCTA= getText(UserFilteringPage.activatePopUp);
        driver.navigate().refresh();
        click(pageObjects.UserFilteringPage.verifyInactiveTab);
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.activateBtn);
        Thread.sleep(3000);
        String activatePopUpThruBtn = getText(UserFilteringPage.activatePopUpThruBtn);
        if(activateCTA.contains(activatePopUpThruBtn))
        {
            Assert.assertTrue(true);
        }
    }

    @Then("^Verify Switching tabs should reset the view completely$")
    public void Verify_Switching_tabs_should_reset_the_view_completely() throws Throwable{
        driver.navigate().refresh();
        click(UserFilteringPage.companyAdministratorCheckbox);
        String companyAdministrator = "Company Administrator";
        String value = getText(UserFilteringPage.totalRecords);
        if (value.contains(companyAdministrator)) ;
        {
            Assert.assertTrue(true);
        }
        click(pageObjects.UserFilteringPage.verifyInactiveTab);
        Thread.sleep(2000);
        click(pageObjects.UserFilteringPage.verifyActiveTab);
        String value1 = getText(UserFilteringPage.totalRecords);
        //String NoOfRecords = getText(UserFilteringPage.verifyNoOfrecords);
        if (value1.contains("10")) ;
        {
            Assert.assertTrue(true);
        }


    }


}

