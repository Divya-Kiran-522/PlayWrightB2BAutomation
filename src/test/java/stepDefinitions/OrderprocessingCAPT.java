package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjects.CheckoutPage;
import pageObjects.LoginPage;

public class OrderprocessingCAPT extends BaseClass {
	LoginPage loginpage = new LoginPage();
	CheckoutPage checkout = new CheckoutPage();

	
	@Then("^User will add CA dropship address$")
	public void user_will_add_CA_dropship_address() throws Throwable {

	    sendKeys(checkout.DropShipAddressFirstName, "Automation");
	    sendKeys(checkout.DropShipAddressLastName, "User");
	    isElementDisplayed(checkout.DropShipAddressHeaderLabel, true);
	    click(checkout.DropShipAddressCountryNameLabel);
	    click("//li[@class='p3-dropdown__item']");
	    page.waitForTimeout(2000);
	    sendKeys(checkout.DropShipAddressLine1, "4879 Blind Bay Road");
	    sendKeys(checkout.DropShipAddressCityName, "Sicamous");
	    isElementDisplayed(checkout.DropShipAddressHeaderLabel, true);
	    click(checkout.DropShipAddressStateNameLabel);
	    click("//input[@value='CA-BC']//parent::label");
	    sendKeys(checkout.DropShipAddressPostalCode, "V0E 2V0");
	    click(checkout.DropShipAddressHeaderLabel);
	    page.waitForTimeout(2000);
	    ScrollToElement(checkout.DropShipAddressSaveButton);
	    jsClick(checkout.DropShipAddressSaveButton);
	    page.waitForTimeout(15000);
	}
}
