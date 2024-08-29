package stepDefinitions;

import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import pageObjects.SupportTabPage;

public class ValidateSupportTab extends BaseClass {

    Actions action = new Actions(driver);
    SupportTabPage supportTabPage = PageFactory.initElements(driver, SupportTabPage.class);
    Actions actions = new Actions(driver);

    @Then("^User click on Support tab$")
    public void User_click_on_Support_tab() throws Throwable{
        isElementDisplayed(supportTabPage.supporttab,true);
        click(supportTabPage.supporttab);
    }

    @Then("^Verify Support tab is opened$")
    public void Verify_Support_tab_is_opened() throws Throwable{
        isElementDisplayed(supportTabPage.verifySupportTab,true);
    }
    /*@Then("^Click on Search tab$")
    public void Click_on_Search_tab() throws Throwable{
        supportSearchField();


        //click(supportTabPage.Search);
    }*/

    @Then("^Search for \"([^\"]*)\"$")
    public void Search_for(String arg1) throws Throwable{
        //sendKeys(supportTabPage.Search, arg1);
        explicitWaitVisible(supportTabPage.verifySupportTab);
        supportSearchField(arg1);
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
