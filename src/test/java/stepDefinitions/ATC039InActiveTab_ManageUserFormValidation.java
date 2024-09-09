package stepDefinitions;

import baseClass.BaseClass;
import cucumber.api.java.en.Then;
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


}

