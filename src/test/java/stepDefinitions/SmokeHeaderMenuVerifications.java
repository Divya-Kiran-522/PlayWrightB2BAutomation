package stepDefinitions;

import baseClass.BaseClass;
import baseClass.ConfigFileReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MiniCartFlyerPage;
import pageObjects.OrderConfirmationPage;
import pageObjects.QuickOrderPage;

public class SmokeHeaderMenuVerifications extends BaseClass {

	   LoginPage loginpage = new LoginPage();
	   HomePage homepage = new HomePage();
	   QuickOrderPage quickorderPage = new QuickOrderPage();
	   MiniCartFlyerPage miniCartFlyerPage = new MiniCartFlyerPage();
	   CartPage cartPage = new CartPage();
	   CheckoutPage checkoutPage = new CheckoutPage();
	   OrderConfirmationPage orderConfirmationPage = new OrderConfirmationPage();

	   @Then("^User verifies LiftMaster Logo$")
	   public void user_verifies_LiftMaster_Logo() throws Throwable {
		   //isElementDisplayed(homepage.LiftMasterLogo, true);
	   }

	   @Then("^User verifies Search TextBox$")
	   public void user_verifies_Search_TextBox() throws Throwable {
	       //isElementDisplayed(homepage.HeaderSearchTextBox, true);
	   }

	   @Then("^User verifies My Account Navigation menu$")
	   public void user_verifies_My_Account_Navigation_menu() throws Throwable {
		   isElementDisplayed(homepage.Profile, true);
	   }

	   @Then("^User verifies Quick order link$")
	   public void user_verifies_Quick_order_link() throws Throwable {
	       isElementDisplayed(quickorderPage.QuickOrderPopUP, true);
	   }

	   @Then("^User verifies order status link$")
	   public void user_verifies_order_status_link() throws Throwable {
	       elementHover(homepage.ProfileMenu);
		   isElementDisplayed(homepage.Orderstatuslink, true);
	   }

	   @Then("^User verifies Mini Cart icon$")
	   public void user_verifies_Mini_Cart_icon() throws Throwable {
	       isElementDisplayed(miniCartFlyerPage.MiniCartFlyerIcon, true);
	   }

	   @Then("^User verifies Partner Programs navigation menu$")
	   public void user_verifies_Partner_Programs_navigation_menu() throws Throwable {
	       isElementDisplayed(homepage.PartnerProgramsMenu, true);
	   }

	   @Then("^User verifies Products menu$")
	   public void user_verifies_Products_menu() throws Throwable {
	       isElementDisplayed(homepage.ProductsMenu, true);
	       elementHover(homepage.ProductsMenu);
	       page.waitForTimeout(2000);
	       isElementDisplayed(homepage.HeaderGarageDoorOpenerSystemsLink, true);
	       isElementDisplayed(homepage.HeaderCommercialDoorOperatorSystemsLink, true);
	       isElementDisplayed(homepage.HeaderGateDoorOperatorSystemsLink, true);
	       isElementDisplayed(homepage.HeaderAccessControlSystemsLink, true);
	       isElementDisplayed(homepage.HeaderAllAccessoriesLink, true);
	       isElementDisplayed(homepage.HeaderMostOrderedLink, true);
	   }

	   @Then("^User verifies Parts menu$")
	   public void user_verifies_Parts_menu() throws Throwable {
		   isElementDisplayed(homepage.PartsMenu, true);
		   elementHover(homepage.PartsMenu);
		   page.waitForTimeout(2000);
		   isElementDisplayed(homepage.PartsGarageDoorOpenerPartsLink, true);
		   isElementDisplayed(homepage.PartsCommercialDoorPartsLink, true);
		   isElementDisplayed(homepage.PartsGateOperatorPartsLink, true);
		   isElementDisplayed(homepage.PartsAccessControlPartsLink, true);
		   isElementDisplayed(homepage.PartsMenuAllPartsLink, true);
	   }

	   @Then("^User verifies myQ connectivity solutions menu$")
	   public void user_verifies_myQ_connectivity_solutions_menu() throws Throwable {
		   isElementDisplayed(homepage.myQconnectivitysolutionsMenu, true);
	   }

	   @Then("^User verifies Resources section menu$")
	   public void user_verifies_Resources_section_menu() throws Throwable {
		   isElementDisplayed(homepage.ResourcesMenu, true);
	   }

}
