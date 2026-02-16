package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjects.ProfilePage;

public class ATC042SalesRepInfoValidation extends BaseClass {
	ProfilePage profilePage= new ProfilePage();

	@Given("^User navigates to salesrep info section$")
	public void user_navigates_to_salesrep_info_section() throws Throwable {
	    ScrollToElement(profilePage.SoldToStateLabel);
	}

	@Given("^User verifies sales rep info web elements$")
	public void user_verifies_sales_rep_info_web_elements() throws Throwable {
	    isElementDisplayed(profilePage.SalesRepName, true);
	    isElementDisplayed(profilePage.SalesRepemailID, true);
	    isElementDisplayed(profilePage.SalesRepMobNum, true);
	}
}
