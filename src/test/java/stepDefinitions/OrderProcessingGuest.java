package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjects.CheckoutPage;
import pageObjects.LoginPage;

public class OrderProcessingGuest extends BaseClass {
	LoginPage loginpage= new LoginPage();
	CheckoutPage checkoutPage = new CheckoutPage();
	   
	@Then("^User will fill details in review order section for guest$")
	public void i_will_fill_details_in_review_order_section_for_guest() throws Throwable {
	    sendKeys(checkoutPage.ReviewDetailsAttentionOfTextBox, "Automation User");
	    sendKeys(checkoutPage.ReviewDetailsJobNameTextBox, "Automation user placing an order");
	}
}
