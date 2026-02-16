package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjects.CheckoutPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.PDPPage;


public class OrderProcessingUSCC extends BaseClass {
	LoginPage loginpage= new LoginPage();
	HomePage homepage = new HomePage();
	PDPPage pdpPage= new PDPPage();
	CheckoutPage checkoutPage= new CheckoutPage();

	@Given("^User will select options from install step in CDO PDP page$")
	public void user_will_select_options_from_install_step_in_CDO_PDP_page() throws Throwable {

		jsClick(pdpPage.TVoltagePhaseLabel3);
		page.waitForTimeout(2000);
		jsClick(pdpPage.THorsePowerLabel3);
		page.waitForTimeout(2000);
		//jsClick(pdpPage.DampEnvironment);
		//page.waitForTimeout(2000);
		jsClick(pdpPage.HostHanding);
		page.waitForTimeout(2000);
		jsClick(pdpPage.CDORollingButton);
	    page.waitForTimeout(2000);
	    ScrollToElement(pdpPage.CDODoorHeightDD);
	    click(pdpPage.CDODoorHeightDD);
	    jsClick(pdpPage.CDODoorHeightDDVal1);
	    page.waitForTimeout(2000);
	    click(pdpPage.CDOKeywaySizeDD);
	    jsClick(pdpPage.CDOKeywaySizeDDVal1);
	    page.waitForTimeout(1000);
	    click(pdpPage.CDOShaftSizeDD);
	    jsClick(pdpPage.CDOShaftSizeDDVal1);
	    page.waitForTimeout(3000);
	    click(pdpPage.CDOSafetyDeiceDD);
	    jsClick(pdpPage.CDOSafetyDeiceDDVal1);
	    page.waitForTimeout(1000);
	}

	@Given("^User will configure H Product in CDO PDP page$")
	public void user_will_configure_H_Product_in_CDO_PDP_page() throws Throwable {

		jsClick(pdpPage.TVoltagePhaseLabel3);
		page.waitForTimeout(2000);
		jsClick(pdpPage.THorsePowerLabel3);
		page.waitForTimeout(2000);
		jsClick(pdpPage.DampEnvironment);
		page.waitForTimeout(2000);
		jsClick(pdpPage.HostHanding);
		page.waitForTimeout(2000);
		jsClick(pdpPage.CDORollingButton);
		page.waitForTimeout(2000);
		ScrollToElement(pdpPage.CDODoorHeightDD);
		click(pdpPage.CDODoorHeightDD);
		jsClick(pdpPage.CDODoorHeightDDVal1);
		page.waitForTimeout(2000);
		jsClick(pdpPage.CDOKeywaySizeDD);
		jsClick(pdpPage.CDOKeywaySizeDDVal1);
		page.waitForTimeout(1000);
		jsClick(pdpPage.CDOShaftSizeDDSelect);
		jsClick(pdpPage.CDOShaftSizeDDVal1);
		page.waitForTimeout(3000);
		jsClick(pdpPage.CDOSafetyDeiceDD);
		jsClick(pdpPage.CDOSafetyDeiceDDVal);
		page.waitForTimeout(1000);
	}


	@Given("^User will click on NO for CDO POPUP$")
	public void User_will_click_on_NO_for_CDO_POPUP() throws Throwable {
		jsClick(pdpPage.CDOPopUPNOButton);
	}

	@Given("^User will Add product to cart from CDO PDP page$")
	public void User_will_Add_product_to_cart_from_CDOPDP_page() throws Throwable {
		page.waitForTimeout(2000);
		jsClick(pdpPage.ProductAddToCartCTA);
		page.waitForTimeout(2000);
	}

	@Given("^User will navigate to homepage$")
	public void User_will_navigate_to_homepage() throws Throwable {
		jsClick(homepage.LiftMasterLogo);
	}

	@Then("^User will scroll to delivery save and click on save$")
	public void User_will_scroll_to_delivery_save_and_click_on_save() throws Throwable {
		ScrollToElement(checkoutPage.ShippingandDeliverySaveButton);
	    jsClick(checkoutPage.ShippingandDeliverySaveButton);
	}
}
