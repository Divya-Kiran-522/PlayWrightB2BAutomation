package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.PDPPage;

public class ATC061SingleSKUPDPOverviewSection extends BaseClass {
	PDPPage pdpPage = new PDPPage();

	@When("^User navigates to PDP page of product \"([^\"]*)\"$")
	public void user_navigates_to_PDP_page_of_product(String arg1) throws Throwable {
		page.navigate(configFileReader.getApplicationUrl()+"p/"+arg1);
	}

	@When("^User navigates to PDP page of SPM product \"([^\"]*)\"$")
	public void user_navigates_to_PDP_page_of__SPM_product(String arg1) throws Throwable {
		page.navigate(configFileReader.getApplicationUrl()+"ATS-Accessories/893MAX/p/"+arg1);
	}

	@Then("^Verifies Gallery section of PDP page$")
	public void verifies_Gallery_section_of_PDP_page() throws Throwable {
	    isElementDisplayed(pdpPage.ProductHeroImage, true);
	    isElementDisplayed(pdpPage.ProductThumbnailImage, true);
	    ScrollToElement(pdpPage.ProductHeroImage);
	    isElementDisplayed(pdpPage.ProductGalleryDownloadIcon, true);
	}

	@Then("^Verifies product details in PDP page$")
	public void verifies_product_details_in_PDP_page() throws Throwable {
		 ScrollToElement(pdpPage.ProductTitle);
		isElementDisplayed(pdpPage.ProductTitle, true);
	    isElementDisplayed(pdpPage.ProductSummary, true);
	    isElementDisplayed(pdpPage.productPrice, true);
	    isElementDisplayed(pdpPage.ProductPriceDisclaimer, true);
	    isElementDisplayed(pdpPage.ProductQTYBox, true);
	    isElementDisplayed(pdpPage.ProductAddToCartCTA, true);
	}
}
