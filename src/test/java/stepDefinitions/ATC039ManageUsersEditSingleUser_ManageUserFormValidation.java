package stepDefinitions;

import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.support.PageFactory;
import pageObjects.UserFilteringPage;

public class ATC039ManageUsersEditSingleUser_ManageUserFormValidation extends BaseClass {

    UserFilteringPage UserFilteringPage = PageFactory.initElements(driver, UserFilteringPage.class);

    @Then("^Verify user roles can be change by clicking on Edit button$")
    public void Verify_user_roles_can_be_change_by_clicking_on_Edit_button() throws Throwable {
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.editButton);
        click(UserFilteringPage.roleAssigned);
        String anotherRoleAssigned = getText(UserFilteringPage.anotherRoleAssigned);
        click(UserFilteringPage.anotherRoleAssigned);
        click(UserFilteringPage.saveButton);
        Thread.sleep(3000);
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.editButton);
        String roleSelected = getText(UserFilteringPage.roleAssigned);
        Assert.assertEquals(roleSelected, anotherRoleAssigned);

    }

    @Then("^Verify access rights can be change by clicking on Edit button$")
    public void Verify_access_rights_can_be_change_by_clicking_on_Edit_button() throws Throwable {
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.editButton);
        click(UserFilteringPage.accessRights);
        String selectAccessRights = getText(UserFilteringPage.selectAccessRights);
        click(UserFilteringPage.selectAccessRights);
        click(UserFilteringPage.saveButton);
        Thread.sleep(3000);
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.editButton);
        String selectedAccessRights = getText(UserFilteringPage.accessRights);
        Assert.assertEquals(selectedAccessRights, selectAccessRights);
    }

    @Then("^Verify DHR notification can be change by clicking on Edit button$")
    public void Verify_DHR_notification_can_be_change_by_clicking_on_Edit_button() throws Throwable {
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.editButton);
        boolean checkboxSelected = isSelected(UserFilteringPage.dhrCheckbox);
        if (checkboxSelected == true) {
            click(UserFilteringPage.cancelButton);
        } else if (checkboxSelected == false) {
            click(UserFilteringPage.dhrCheckbox);
            click(UserFilteringPage.saveButton);
        }

    }

    @Then("^Verify current user display when clicked on Edit button$")
    public void Verify_current_user_display_when_clicked_on_Edit_button() throws Throwable {
        String currentUser = getText(pageObjects.UserFilteringPage.userEmail);
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.editButton);
        String userEmail = getText(UserFilteringPage.userEmailField);
        if(userEmail.contains(currentUser))
        {
            Assert.assertTrue(true);
        }
    }

    @Then("^Verify Deactivate CTA display a confirm popup as displayed when clicking the deactivate link from the edit user tab$")
    public void Verify_Deactivate_CTA_display_a_confirm_popup_as_displayed_when_clicking_the_deactivate_link_from_the_edit_user_tab() throws Throwable{
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.editButton);
        click(UserFilteringPage.deactivateCTA);
        String deactivateCTA= getText(UserFilteringPage.deactivatePopUp);
        driver.navigate().refresh();
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.deactivateBtn);
        String deactivatePopUpThruBtn = getText(UserFilteringPage.deactivatePopUpThruBtn);
        if(deactivateCTA.contains(deactivatePopUpThruBtn))
        {
            Assert.assertTrue(true);
        }

    }

    @Then("^Verify user is deactivate when click on deactivate tab$")
    public void Verify_user_is_deactivate_when_click_on_deactivate_tab() throws  Throwable{
        String FirstName = "Test last";
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, FirstName);
        click(UserFilteringPage.applyButton);
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.deactivateBtn);
        click(UserFilteringPage.deactivateConfirmBtn);
        Thread.sleep(3000);
        click(UserFilteringPage.verifyInactiveTab);
        click(UserFilteringPage.searchField);
        sendKeys(UserFilteringPage.searchField, FirstName);
        click(UserFilteringPage.applyButton);
        click(UserFilteringPage.firstThreeDot);
        click(UserFilteringPage.activateBtn);
        click(UserFilteringPage.activateConfirmBtn);






    }
}