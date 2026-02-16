package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Then;
import pageObjects.ProfilePage;

public class ATC036CommunicationPrefValidation extends BaseClass {
	ProfilePage profilePage= new ProfilePage();

	@Then("^User verifies communication preferences link$")
	public void user_verifies_communication_preferences_link() throws Throwable {
	    isElementDisplayed(profilePage.CommunicationPrefLink, true);	    
	}

	@Then("^click on communication preferences link$")
	public void click_on_communication_preferences_link() throws Throwable {
	    ScrollToElement(profilePage.CommunicationPrefLink);	
	    jsClick(profilePage.CommunicationPrefLink);
	    page.waitForTimeout(3000);
	}

	@Then("^verify communication preferences window web elements$")
	public void verify_communication_preferences_window_web_elements() throws Throwable {
	    isElementDisplayed(profilePage.CommunicationPrefHeading, true);	
	    //isElementDisplayed("//input[@value='Save Preferences']", true);
	    page.navigate(configFileReader.getApplicationUrl());
	}
}
