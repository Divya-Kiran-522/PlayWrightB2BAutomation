package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.PDPPage;

public class ATC063SingleSKUPDPDownloadICONValid extends BaseClass {
	PDPPage pdpPage = new PDPPage();

	@Then("^User clicks on download icon$")
	public void user_clicks_on_download_icon() throws Throwable {
	    ScrollToElement(pdpPage.ProductHeroImage);
		jsClick(pdpPage.ProductGalleryDownloadIcon);
	    page.waitForTimeout(2000);
	}

	@Then("^user verifies elements in download pop up section$")
	public void user_verifies_elements_in_download_pop_up_section() throws Throwable {
	    isElementDisplayed(pdpPage.MarketingAssets, true);
	    isElementDisplayed(pdpPage.DownloadImage1, true);
	    isElementDisplayed(pdpPage.JPEG1, true);
	    isElementDisplayed(pdpPage.PNG1, true);
	    isElementDisplayed(pdpPage.Logo1Heading, true);
	    isElementDisplayed(pdpPage.Logo2Heading, true);
	    isElementDisplayed(pdpPage.Logo3Heading, true);
	}
}
