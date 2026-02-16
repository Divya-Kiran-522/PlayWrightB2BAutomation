package stepDefinitions;

import org.junit.Assert;
import baseClass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.PDPPage;
import pageObjects.SearchResultsPage;
import pageObjects.StickyHeaderPage;

public class ATC089MyAccountStickyHeaderValidation extends BaseClass {
	StickyHeaderPage stickyPage = new StickyHeaderPage();

	@Given("^Scroll to bottom for sticky navigation$")
	public void scroll_to_bottom_for_sticky_navigation() throws Throwable {
	    scrollBottom();
	}

	@Given("^verify sticky navigation in My account page$")
	public void verify_sticky_navigation_in_My_account_page() throws Throwable {
	    isElementDisplayed(stickyPage.StickyNavigBar, true);
	    isElementDisplayed(stickyPage.ProfileStickyLink, true);
	    isElementDisplayed(stickyPage.CompanyInfoStickyLink, true);
	    isElementDisplayed(stickyPage.ManageUserStickyLink, true);
	    isElementDisplayed(stickyPage.ManageInvitationStickyLink, true);
	    jsClick(stickyPage.CompanyInfoStickyLink);
	    jsClick(stickyPage.ManageInvitationStickyLink);
	    jsClick(stickyPage.ManageUserStickyLink);
	    jsClick(stickyPage.ProfileStickyLink);
	}
}
