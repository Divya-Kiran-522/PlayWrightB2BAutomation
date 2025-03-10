package stepDefinitions;


import gherkin.lexer.Th;
import org.openqa.selenium.By;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import baseClass.BaseClass;
import baseClass.ConfigFileReader;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import pageObjects.*;

import java.util.concurrent.TimeUnit;

public class B2BALLUsers extends BaseClass {
	
	   LoginPage loginpage = PageFactory.initElements(driver, LoginPage.class);
	   HomePage homepage = PageFactory.initElements(driver, HomePage.class);
	   QuickOrderPage quickorderPage = PageFactory.initElements(driver, QuickOrderPage.class);
	   MiniCartFlyerPage miniCartFlyerPage = PageFactory.initElements(driver, MiniCartFlyerPage.class);
	   CartPage cartPage = PageFactory.initElements(driver, CartPage.class);
	   CheckoutPage checkoutPage = PageFactory.initElements(driver, CheckoutPage.class);
	   OrderConfirmationPage orderConfirmationPage = PageFactory.initElements(driver, OrderConfirmationPage.class);
	   BackOfficePage backOfficePage = PageFactory.initElements(driver, BackOfficePage.class);
	   public static ConfigFileReader configFileReader = new ConfigFileReader();

	   Actions actions = new Actions(driver);


	   
	@Given("^User will log in as US registered Payment Term user$")
	public void user_will_log_in_as_US_registered_Payment_Term_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
		sendKeys(loginpage.userName, "automationuseruspt@mailinator.com");
	   sendKeys(loginpage.password, "12341234");
	   jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	   }

	@Given("^User will log in as SPM US registered user$")
	public void user_will_log_in_as_SPM_US_registered_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
		sendKeys(loginpage.userName, "automationuserusbuilderspm@mailinator.com");
		sendKeys(loginpage.password, "Test@123");
		jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	}


	@Given("^User will log in as SPM CA registered user$")
	public void user_will_log_in_as_SPM_CA_registered_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
		sendKeys(loginpage.userName, "uat-bert@uat-adcodoors.com");
		sendKeys(loginpage.password, "12341234");
		jsClick(loginpage.signinButton);
		Thread.sleep(2000);

	}
	
	@Given("^User will log in as No order Limited Pricing user$")
	public void user_will_log_in_as_No_order_Limited_Pricing_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
	   sendKeys(loginpage.userName, "noorderwithlimitedpricing@mailinator.com");
	   sendKeys(loginpage.password, "Test@123");
	   jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	}


	
	@Given("^User will log in as No order No Pricing user$")
	public void user_will_log_in_as_No_order_No_Pricing_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
	   sendKeys(loginpage.userName, "noorderorpricing@mailinator.com");
	   sendKeys(loginpage.password, "Test@123");
	   jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	}
	
	@Given("^User will log in as US no order with pricing user$")
	public void User_will_log_in_as_US_no_order_with_pricing_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
	   sendKeys(loginpage.userName, "noorderwithpricing@mailinator.com");
	   sendKeys(loginpage.password, "Test@123");
	   jsClick(loginpage.signinButton);
		Thread.sleep(5000);
	}
	
	@Given("^User will log in as US registered Payment Term user Non BBU$")
	public void user_will_log_in_as_US_registered_Payment_Term_user_Non_BBU() throws Throwable {
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
	   sendKeys(loginpage.userName, "divya.kiran@yahoo.com");
	   sendKeys(loginpage.password, "12341234");
	   jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	}

	@Given("^User will log in as CA registered Credit card user$")
	public void user_will_log_in_as_CA_registered_Credit_card_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
	   sendKeys(loginpage.userName, "automationusercacc@mailinator.com");
	   sendKeys(loginpage.password, "12341234");
	   jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	}
	
	@Given("^User will log in as CA Guest user$")
	public void user_will_log_in_as_CA_Guest_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
	   sendKeys(loginpage.userName, "automationguestuserca@mailinator.com");
	   sendKeys(loginpage.password, "12341234");
	   jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	}
	
	@Given("^User will log in as CA registered Payment Term user$")
	public void user_will_log_in_as_CA_registered_Payment_Term_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
	   sendKeys(loginpage.userName, "automationusercapt@mailinator.com");
	   sendKeys(loginpage.password, "12341234");
	   jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	}
	
	@Given("^User will log in as US registered Credit card user$")
	public void user_will_log_in_as_US_registered_Credit_card_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
	   sendKeys(loginpage.userName, "automationuseruscc@mailinator.com");
	   sendKeys(loginpage.password, "12341234");
	   jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	}

	@Given("^User will log in as Most ordered products user$")
	public void user_will_log_in_as_Most_ordered_products_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
		sendKeys(loginpage.userName, "uat-dkidd@uat-re-sourceind.com");
		sendKeys(loginpage.password, "12341234");
		jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	}
	
	@Given("^User will log in as US Guest user$")
	public void user_will_log_in_as_US_Guest_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
	   sendKeys(loginpage.userName, "automationguestuserus@mailinator.com");
	   sendKeys(loginpage.password, "12341234");
	   jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	}
	
	@Given("^User will log in as US NonBBU user$")
	public void user_will_log_in_as_US_NonBBU_user_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
	   sendKeys(loginpage.userName, "automationusernonbbu@mailinator.com");
	   sendKeys(loginpage.password, "12341234");
	   jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	
	}

	@Given("^User will log in as US Order History registered Payment Term user$")
	public void user_will_log_in_as_US_Order_History_registered_Payment_Term_user() throws Throwable {
		Thread.sleep(3000);
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
		sendKeys(loginpage.userName, "qa1-orderhistory@mailinator.com");
		sendKeys(loginpage.password, "12341234");
		jsClick(loginpage.signinButton);
		Thread.sleep(2000);
	}

	@Given("^User will log in as CPS US Order History registered Payment Term user$")
	public void user_will_log_in_as_CPS_US_Order_History_registered_Payment_Term_user() throws Throwable {
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
		sendKeys(loginpage.userName, "qa1-cpsg-orderhistory@mailinator.com");
		sendKeys(loginpage.password, "Test@123");
		jsClick(loginpage.signinButton);
	}

	@Given("^User will log in as Amarr US Order History registered Payment Term user$")
	public void user_will_log_in_as_Amarr_US_Order_History_registered_Payment_Term_user() throws Throwable {
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
		sendKeys(loginpage.userName, "qa1-entrematic-orderhistory@mailinator.com");
		sendKeys(loginpage.password, "Test@123");
		jsClick(loginpage.signinButton);
	}

	@Given("^User verify log in is successful$")
	public void user_verify_log_in_is_successful() throws Throwable {
		Thread.sleep(3000);
		actions.moveToElement(homepage.HeroBanner).click();
	    //isElementDisplayed(homepage.HeroBanner, true);
		//Screenshot(homepage.HeroBanner);

		/*if(!driver.findElements(By.id("onetrust-accept-btn-handler")).isEmpty()){
			
			click(homepage.acceptCookies);
		 }else{
		        
		 }
		searchTextBoxDisplayed("atomic-search-box[class='search-box-item hydrated']", "div[class='grow flex items-center']");*/
	}

	@Then("^User will Add products to cart using quick order \"([^\"]*)\"$")
	public void i_will_Add_products_to_cart_using_quick_order(String arg1) throws Throwable {
		//isElementDisplayed(quickorderPage.QuickOrderPopUP,true);
		actions.moveToElement(quickorderPage.QuickOrderPopUP).click();
		Thread.sleep(2000);
		jsClick(quickorderPage.QuickOrderPopUP);
		Thread.sleep(2000);
	    sendKeys(quickorderPage.QuickOrderTextBox, arg1);
		Thread.sleep(2000);
	    jsClick(quickorderPage.QuickOrderAddToCart);
	    Thread.sleep(2000);
	}

	@Then("^User will click on Mini cart flyer$")
	public void i_will_click_on_Mini_cart_flyer() throws Throwable {
	    Thread.sleep(5000);
		jsClick(miniCartFlyerPage.MiniCartFlyerIcon);
	}

	@Then("^User will proceed to cart page from mini cart flyer$")
	public void i_will_proceed_to_cart_page_from_mini_cart_flyer() throws Throwable {
		jsClick(miniCartFlyerPage.MiniCartFlyerCheckout);
		Thread.sleep(5000);


	}

	@When("^User click on Checkout button in cart page$")
	public void i_click_on_Checkout_button_in_cart_page() throws Throwable {
	    jsClick(cartPage.CartPageCheckoutButton);
	}

	@Then("^User will Click on Reviewitems and view cart CTA$")
	public void user_will_Click_on_Reviewitems_and_view_cart_CTA() throws Throwable {
		jsClick(cartPage.RemoveItemsViewCart);
	}

	@Then("^User Navigates to Checkout page$")
	public void user_Navigates_to_Checkout_page() throws Throwable {
	    isElementDisplayed(checkoutPage.CheckoutPageHeader, true);
	}

	@Then("^I will select ship to delivery address$")
	public void i_will_select_ship_to_delivery_address() throws Throwable {
	    
	}
	
	@Then("^I will click on Add new Address$")
	public void i_will_click_on_Add_new_Address() throws Throwable {
	    click(checkoutPage.GuestAddnewAddress);
	}
	
	@Then("^User will add guest new address$")
	public void User_will_add_guest_new_address() throws Throwable {
	    
	}
	
	

	@Then("^User will select shipping method$")
	public void i_will_select_shipping_method() throws Throwable {
	    
	}

	@Then("^User will Click on shipping delivery Save button$")
	public void User_will_Click_on_shipping_delivery_Save_button() throws Throwable {
		ScrollToElement(checkoutPage.ShippingandDeliverySaveButton);
	    jsClick(checkoutPage.ShippingandDeliverySaveButton);
	}

	@Then("^User will fill details in review order section$")
	public void i_will_fill_details_in_review_order_section() throws Throwable {
		isElementDisplayed(checkoutPage.ReviewDetailsAttentionOfTextBox, true);
		sendKeys(checkoutPage.ReviewDetailsAttentionOfTextBox, "Automation User");
	    sendKeys(checkoutPage.ReviewDetailsPONumberTextBox, "Automation Test Number");
	    sendKeys(checkoutPage.ReviewDetailsJobNameTextBox, "Automation user placing an order");
	    Thread.sleep(2000);
	}

	@Then("^click on place order$")
	public void click_on_place_order() throws Throwable {
		isElementDisplayed(checkoutPage.CheckoutStickyPlaceOrderButton, true);
		Thread.sleep(2000);
	    jsClick(checkoutPage.CheckoutStickyPlaceOrderButton);
	}


	@Then("^User will be redirected to order confirmation page$")
	public void user_will_be_redirected_to_order_confirmation_page() throws Throwable {
		isElementDisplayed(orderConfirmationPage.OrderConfMessageText, true);
	}


}
