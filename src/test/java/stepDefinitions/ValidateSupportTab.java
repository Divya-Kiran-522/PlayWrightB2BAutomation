package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Then;
import pageObjects.SupportTabPage;

public class ValidateSupportTab extends BaseClass {
    SupportTabPage supportTabPage = new SupportTabPage();
    @Then("^User click on Support tab$")
    public void User_click_on_Support_tab() throws Throwable{
        isElementDisplayed(supportTabPage.supporttab,true);
        click(supportTabPage.supporttab);
    }

    @Then("^Verify Support tab is opened$")
    public void Verify_Support_tab_is_opened() throws Throwable{
        isElementDisplayed(supportTabPage.verifySupportTab,true);
    }


    @Then("^Search for \"([^\"]*)\"$")
    public void Search_for(String arg1) throws Throwable{
        //sendKeys(supportTabPage.Search, arg1);
        explicitWaitVisible(supportTabPage.verifySupportTab);
        searchSupport(arg1);
        page.waitForTimeout(5000);
    }

    @Then("^Verify correct tabs are opened$")
    public void Verify_correct_tabs_are_opened() throws Throwable{
        isElementDisplayed(supportTabPage.SupportFirstSubTab,true);
        isElementDisplayed(supportTabPage.SupportSecondSubTab,true);
        isElementDisplayed(supportTabPage.SupportThirdSubTab,true);
        isElementDisplayed(supportTabPage.SupportFourthSubTab,true);
        isElementDisplayed(supportTabPage.SupportFifthSubTab,true);





    }





}
