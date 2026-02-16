package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CheckoutPage;
import pageObjects.HomePage;
import pageObjects.PDPPage;


public class OrderProcessingUSPTDropship extends BaseClass {
	PDPPage pdpPage = new PDPPage();
	CheckoutPage checkout = new CheckoutPage();
	HomePage homePage = new HomePage();

	String pdpurl = configFileReader.getApplicationUrl();


	@Given("^User will navigate to PDP page of product \"([^\"]*)\"$")
	public void user_will_navigate_to_PDP_page_of_product(String arg1) throws Throwable {
		page.navigate(pdpurl+arg1);
	}

	@Then("^user add Products to cart \"([^\"]*)\"$")
	public void user_add_Products_to_cart(String arg1) throws Throwable {
		page.navigate(pdpurl+arg1);
		page.waitForTimeout(2000);
		jsClick(pdpPage.ProductAddToCartCTA);
	}

	@And("^Click on CheckoutCTA on Pop Up$")
	public void Click_on_CheckoutCTA_on_Pop_Up() throws Throwable {
		page.evaluate("document.body.style.zoom='95%'");
		page.waitForTimeout(4000);
		jsClick(pdpPage.CDOPopUPNOButton);
		page.waitForTimeout(4000);
		page.reload();
	}

	@Given("^User will Add product to cart from PDP page$")
	public void user_will_Add_product_to_cart_from_PDP_page() throws Throwable {
		page.waitForTimeout(2000);
		jsClick(pdpPage.ProductAddToCartCTA);
		page.waitForTimeout(2000);
		jsClick(pdpPage.ChecoutCTAPOPUP);
		page.waitForTimeout(2000);
		page.reload();
	}
	@Then("^User will click on CA address link$")
	public void user_will_click_on_CA_address_link() throws Throwable {
		page.waitForTimeout(5000);
		jsClick(checkout.GuestAddnewAddress);
	}
	@Then("^User will click on dropship address link$")
	public void user_will_Click_on_dropship_address_link() throws Throwable {
		page.waitForTimeout(5000);
		jsClick(checkout.AddDropshipAddressLink);
		page.waitForTimeout(5000);
	}
	@Then("^User will verify elements present in dropship address pop up$")
	public void user_will_verify_elements_present_in_dropship_address_pop_up() throws Throwable {
	    isElementDisplayed(checkout.DropShipAddressHeaderLabel, true);
	    isElementDisplayed(checkout.DropShipAddressRequiredLabel, true);
	    isElementDisplayed(checkout.DropShipAddressFirstNameLabel, true);
	    isElementDisplayed(checkout.DropShipAddressLastNameLabel, true);
	    isElementDisplayed(checkout.DropShipAddressFirstName, true);
	    isElementDisplayed(checkout.DropShipAddressLastName, true);
	    isElementDisplayed(checkout.DropShipAddressCountryNameLabel, true);
	    isElementDisplayed(checkout.DropShipAddressAddress1Label, true);
	    isElementDisplayed(checkout.DropShipAddressLine1, true);
	    isElementDisplayed(checkout.DropShipAddressLine2, true);
	    isElementDisplayed(checkout.DropShipAddressCityNameLabel, true);
	    isElementDisplayed(checkout.DropShipAddressCityName, true);
	    isElementDisplayed(checkout.DropShipAddressPostalCode, true);
	    isElementDisplayed(checkout.DropShipAddressPostalCodeLabel, true);
	    isElementDisplayed(checkout.DropShipAddressCancelButton, true);
	    isElementDisplayed(checkout.DropShipAddressSaveButton, true);
	}

	@Then("^User will add US dropship address$")
	public void user_will_add_US_dropship_address() throws Throwable {
	    sendKeys(checkout.DropShipAddressFirstName, "Automation");
	    sendKeys(checkout.DropShipAddressLastName, "User");
	    isElementDisplayed(checkout.DropShipAddressHeaderLabel, true);
	    click(checkout.DropShipAddressCountryNameLabel);
	    click("//li[@class='p3-dropdown__item']");
	    page.waitForTimeout(2000);
	    sendKeys(checkout.DropShipAddressLine1, "581  Glen Street");
	    sendKeys(checkout.DropShipAddressCityName, "Buffalo");
	    isElementDisplayed(checkout.DropShipAddressHeaderLabel, true);
	    click(checkout.DropShipAddressStateNameLabel);
	    click("//input[@value='US-AZ']//parent::label");
	    sendKeys(checkout.DropShipAddressCityName, "Kentucky");
	    sendKeys(checkout.DropShipAddressPostalCode, "42716");
	    click(checkout.DropShipAddressHeaderLabel);
	    page.waitForTimeout(2000);
	    ScrollToElement(checkout.DropShipAddressSaveButton);
	    jsClick(checkout.DropShipAddressSaveButton);
	    page.waitForTimeout(15000);
	}



}
