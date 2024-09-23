package stepDefinitions;

import java.util.Random;

import org.openqa.selenium.support.PageFactory;

import baseClass.BaseClass;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import pageObjects.*;

public class ATC108ValidationofSavedCartdetailsPage extends BaseClass {
    SavedCartDetailsPage savecartdetailsPage = PageFactory.initElements(driver, SavedCartDetailsPage.class);
    SaveCartPage savecartPage= PageFactory.initElements(driver, SaveCartPage.class);

    @Then("^User Clicks on saved cart name$")
    public void user_Clicks_on_saved_cart_name() throws Throwable {
            jsClick(savecartdetailsPage.SavedCartFirstCard);
    }

    @Then("^User Validates the saved cart page details$")
    public void user_Validates_the_saved_cart_page_details() throws Throwable {
        isElementDisplayed(savecartdetailsPage.SavedCartName, true);
        isElementDisplayed(savecartdetailsPage.SavedCartDescriptionLabel, true);
        isElementDisplayed(savecartdetailsPage.SavedCartDisclaimerText, true);
        isElementDisplayed(savecartdetailsPage.SavedCartProductName, true);
        isElementDisplayed(savecartdetailsPage.SavedCartProductDesc, true);
        isElementDisplayed(savecartdetailsPage.SavedCartProductPrice, true);
        isElementDisplayed(savecartdetailsPage.SavedCartDeleteCTA, true);
        isElementDisplayed(savecartdetailsPage.SavedCartEditCTA, true);
        isElementDisplayed(savecartdetailsPage.SavedCartRestoreCTA, true);
        //jsClick(savecartdetailsPage.SavedCartDeleteCTA);
    }

}