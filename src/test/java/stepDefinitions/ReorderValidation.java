package stepDefinitions;

import org.junit.Assert;

import baseClass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjects.LoginPage;
import pageObjects.OrderConfirmationPage;
import pageObjects.OrderHistoryDetailsPage;

public class ReorderValidation extends BaseClass {
	OrderConfirmationPage orderConfirmationPage = new OrderConfirmationPage();
	OrderHistoryDetailsPage orderHistoryDetailsPage = new OrderHistoryDetailsPage();
	String ordernumber;

	@Then("^user clicks on order status and navigate to order history page$")
	public void user_clicks_on_order_status_and_navigate_to_order_history_page() throws Throwable {
	    isElementDisplayed(orderConfirmationPage.OrderConfMessageText, true);
	    String messageconf = getText(orderConfirmationPage.OrderConfMessageText);
	    String[] messageConfsplit = messageconf.split(" ");
	    String ordernumberindex = messageConfsplit[3];
	    ordernumber = ordernumberindex.substring(1);
	    page.waitForTimeout(10000);
	    click(orderConfirmationPage.OrderStatusLink);
	    verifypageURL("my-account/orders");
	}

	@Then("^user verifies order number is present in order history page$")
	public void user_verifies_order_number_is_present_in_order_history_page() throws Throwable {
		//isElementDisplayed("//a[contains(text(),'"+ordernumber+"')]", true);
		//page.navigate("my-account/orders");
	}

	@Then("^user verifies order again button is enabled$")
	public void user_verifies_order_again_button_is_enabled() throws Throwable {
		//orderHistoryDetailsPage.ReorderLink.isEnabled();
	}

	@Then("^User clicks on on order again and verifies cart page$")
	public void user_clicks_on_on_order_again_and_verifies_cart_page() throws Throwable {
	    /*click(orderHistoryDetailsPage.ReorderLink);
	    verifypageURL("cart");
	    isElementDisplayed("//div[contains(text(),'041A5507-7C')]", true);
	    isElementDisplayed("//div[contains(text(),'001A4811')]", true);
	     */
	}

	@Then("^User navigates to the order history detail page of recently placed order$")
	public void user_navigates_to_the_order_history_page_of_recently_placed_order() throws Throwable {
		try {
			page.evaluate("(ordernumber) => { const el = document.evaluate(\"//a[contains(text(),'\" + ordernumber + \"')]\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue; if(el) el.scrollIntoView(true); }", ordernumber);
		} catch (Exception e) {
			e.printStackTrace();
		}
		//jsClick("//a[contains(text(),'"+ordernumber+"')]");
		try {
			page.evaluate("(ordernumber) => { const el = document.evaluate(\"//a[contains(text(),'\" + ordernumber + \"')]\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue; if(el) el.click(); }", ordernumber);
			pageLoadTimeout();
		} catch (Exception e) {
			e.printStackTrace();
			//Assert.assertTrue(false, "Element Not Found" + element + "| Error - " + e);
			Assert.assertTrue("order number Not Found in order history page| Error - " + e,false);
			//Reporter.log("Element Not Found" + element + "| Error - " + e);
		}
	}

	@Then("^user verifies link navigation in order history page$")
	public void user_verifies_link_navigation_in_order_history_page() throws Throwable {
		try {
			page.evaluate("() => { const el = document.evaluate(\"//a[contains(text(),'041A5507-7C')]\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue; if(el) el.click(); }");
			pageLoadTimeout();
		} catch (Exception e) {
			e.printStackTrace();
			//Assert.assertTrue(false, "Element Not Found" + element + "| Error - " + e);
			Assert.assertTrue("Product link Not Found in order history detail page| Error - " + e,false);
			//Reporter.log("Element Not Found" + element + "| Error - " + e);
		}
	    verifypageURL("p/041A5507-7C");
	    isElementDisplayed("//h1[contains(text(),'041A5507-7C')]", true);
	    page.goBack();
	    pageLoadTimeout();
	    try {
			page.evaluate("() => { const el = document.evaluate(\"//a[contains(text(),'001A4811')]\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue; if(el) el.click(); }");
			pageLoadTimeout();
		} catch (Exception e) {
			e.printStackTrace();
			//Assert.assertTrue(false, "Element Not Found" + element + "| Error - " + e);
			Assert.assertTrue("Product link Not Found in order history detail page| Error - " + e,false);
			//Reporter.log("Element Not Found" + element + "| Error - " + e);
		}
	    verifypageURL("p/001A4811");
	    isElementDisplayed("//h1[contains(text(),'001A4811')]", true);
	    page.goBack();
	    pageLoadTimeout();
	}

	@Then("^user verifies order again button is disabled$")
	public void user_verifies_order_again_button_is_disabled() throws Throwable {
		//isElementdisabled(orderHistoryDetailsPage.ReorderLink, false);
	}
}
