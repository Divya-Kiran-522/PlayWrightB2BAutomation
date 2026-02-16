package stepDefinitions;

import java.util.Random;

import baseClass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.*;

public class ATC108ValidationofSavedCartdetailsPage extends BaseClass {
    SavedCartDetailsPage savecartdetailsPage = new SavedCartDetailsPage();
    SaveCartPage savecartPage= new SaveCartPage();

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
