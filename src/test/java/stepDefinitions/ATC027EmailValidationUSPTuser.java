package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjects.OrderConfirmationPage;

public class ATC027EmailValidationUSPTuser extends BaseClass {
	OrderConfirmationPage orderConfirmationPage= new OrderConfirmationPage();
	String ordernumber;
	@Then("^user naviagates to mailinator website$")
	public void user_naviagates_to_mailinator_website() throws Throwable {
		isElementDisplayed(orderConfirmationPage.OrderConfMessageText, true);
	    String messageconf = getText(orderConfirmationPage.OrderConfMessageText);
	    String[] messageConfsplit = messageconf.split(" ");
	    String ordernumberindex = messageConfsplit[3];
	    ordernumber = ordernumberindex.substring(1);
	}

	@Then("^navigates to user inbox \"([^\"]*)\"$")
	public void navigates_to_user_inbox(String arg1) throws Throwable {
	    page.waitForTimeout(40000);
		page.navigate("https://www.mailinator.com/v4/public/inboxes.jsp?to="+arg1);
	    pageLoadTimeout();
	}

	@Then("^verifies email receipt and navigate to mail body$")
	public void verifies_email_receipt_and_navigate_to_mail_body() throws Throwable {
	    isElementDisplayed("//td[contains(text(),'Order Confirmation: "+ordernumber+"')]", true);
	    click("//td[contains(text(),'Order Confirmation: "+ordernumber+"')]");
	    page.waitForTimeout(2000);
	}

	@Then("^verifies web elements in email confirmation body$")
	public void verifies_web_elements_in_email_confirmation_body() throws Throwable {
		page.waitForTimeout(1000);
		isElementDisplayed("//span[contains(text(),'Thank you for placing an order with LiftMaster!')]", true);
		try {
			page.evaluate("(el) => el.scrollIntoView(true)", page.locator("xpath=//span[contains(text(),'Order Confirmation Number')]").elementHandle());
		} catch (Exception e) {
			e.printStackTrace();
		}
		isElementDisplayed("//span[contains(text(),'Order Confirmation Number')]", true);
		isElementDisplayed("//span[contains(text(),'"+ordernumber+"')]", true);
		try {
			page.evaluate("(el) => el.scrollIntoView(true)", page.locator("xpath=//span[contains(text(),'Shipping Information')]").elementHandle());
		} catch (Exception e) {
			e.printStackTrace();
		}
		isElementDisplayed("//span[contains(text(),'Shipping Information')]", true);
		isElementDisplayed("//span[contains(text(),'Order Summary')]", true);
		isElementDisplayed("//span[contains(text(),'Subtotal')]", true);
		isElementDisplayed("//span[contains(text(),'Total')]", true);
		try {
			page.evaluate("(el) => el.scrollIntoView(true)", page.locator("xpath=//span[contains(text(),'300 Windsor Drive Oak Brook, IL, 60523')]").elementHandle());
		} catch (Exception e) {
			e.printStackTrace();
		}
		isElementDisplayed("//span[contains(text(),'The Chamberlain Group LLC - 300')]", true);
		isElementDisplayed("//span[contains(text(),'300 Windsor Drive Oak Brook, IL, 60523')]", true);
		page.navigate(configFileReader.getApplicationUrl());
	}
}
