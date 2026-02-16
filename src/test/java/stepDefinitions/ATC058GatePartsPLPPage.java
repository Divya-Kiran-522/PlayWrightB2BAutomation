package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.PLPPage;

public class ATC058GatePartsPLPPage extends BaseClass {
	PLPPage plpPage = new PLPPage();
	HomePage homepage = new HomePage();

	@When("^User navigates to Gate Parts PLP page$")
	public void user_navigates_to_Gate_Parts_PLP_page() throws Throwable {
		page.navigate(configFileReader.getApplicationUrl()+"c/9");
	}

	@Then("^Verifies header elements in Gate Parts PLP page$")
	public void verifies_header_elements_in_Gate_Parts_PLP_page() throws Throwable {
		isElementDisplayed(plpPage.GatePartsTitle, true);
		isElementDisplayed(plpPage.PriceDisclaimerPLP, true);
	    //searchElementDisplayed("atomic-tab[id='tab-products']", "button[part='tab tab--active']");
	}

	@Then("^Verifies fourth product card and its attributes in Gate Parts PLP page$")
	public void verifies_fourth_product_card_and_its_attributes_in_Gate_Parts_PLP_page() throws Throwable {
         if(page.locator("xpath=//*[@id='onetrust-accept-btn-handler']").all().size() > 0){

			click(homepage.acceptCookies);
		 }else{

		 }
		page.waitForTimeout(3000);
		searchProductCardDetails("atomic-result-list[class='hydrated']", "div > div > div:nth-child(1) > a", "atomic-field-condition[class='field hydrated']");
		searchProductCardDetails("atomic-result-list[class='hydrated']", "div > div > div:nth-child(1) > a", "atomic-result-section-title[class='hydrated']");
		searchProductCardDetails("atomic-result-list[class='hydrated']", "div > div > div:nth-child(1) > a", "atomic-result-section-title-metadata[class='hydrated']");
		searchProductCardDetails("atomic-result-list[class='hydrated']", "div > div > div:nth-child(1) > a", "atomic-result-section-actions[class='hydrated']");
	}

	@Then("^User verifies category facet section in Gate Parts PLP page$")
	public void user_verifies_category_facet_section_in_Gate_Parts_PLP_page() throws Throwable {
         if(page.locator("xpath=//*[@id='onetrust-accept-btn-handler']").all().size() > 0){

			click(homepage.acceptCookies);
		 }else{

		 }
		searchFacet("atomic-category-facet[class='hydrated']", "div[part='facet']");
	}

	@Then("^User verifies Price facet section in Gate Parts PLP page$")
	public void user_verifies_Price_facet_section_in_Gate_Parts_PLP_page() throws Throwable {
		searchFacet("atomic-numeric-facet[facet-id='price-facet']", "div[part='facet']");
	}

	@Then("^user clicks on Gate Parts category facet section and verify correct resultset by count$")
	public void user_clicks_on_Gate_Parts_category_facet_section_and_verify_correct_resultset_by_count() throws Throwable {
		searchFacetClick("atomic-category-facet[class='hydrated']", "button[part='label-button']");
	}
}
