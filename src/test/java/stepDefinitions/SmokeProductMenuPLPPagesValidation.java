package stepDefinitions;

import java.util.Properties;

import org.junit.Assert;
import baseClass.BaseClass;
import baseClass.ConfigFileReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.PLPPage;

public class SmokeProductMenuPLPPagesValidation extends BaseClass {
	
	   String appurlPLP = configFileReader.getApplicationUrl();
	   PLPPage pLPPage = new PLPPage();
	   
	   @Then("^User navigates to garage door opener systems$")
	   public void user_navigates_to_garage_door_opener_systems() throws Throwable {
	       page.navigate(appurlPLP+"Products/Garage-Door-Opener-Systems/c/15-11");
	   }

	   @Then("^Verify page by URL \"([^\"]*)\"$")
	   public void verify_page_by_URL(String arg1) throws Throwable {
		   page.waitForTimeout(3000);
		   verifypageURL(arg1);
	   }

	   @Then("^Verify Page by title \"([^\"]*)\"$")
	   public void verify_Page_by_title(String arg1) throws Throwable {
		   page.waitForTimeout(3000);
	       verifypagetitle(arg1);
	   }

	   @Then("^verify Page by product count$")
	   public void verify_Page_by_product_count() throws Throwable {
		  page.waitForTimeout(5000);
	      String productcount = getText(pLPPage.PLPproductcount);
	      productcount = productcount.substring(1, productcount.length()-1);
	      int productcountint = Integer.valueOf(productcount);
	      if (productcountint == 0)
	      {
	    	  throw new Exception("No products present in PLP page");
	      }
	   }

	   @Then("^User navigates to Commercial door operator systems$")
	   public void user_navigates_to_Commercial_door_operator_systems() throws Throwable {
		   page.navigate(appurlPLP+"Products/Commercial-Door-Operator-Systems/c/20-11");
	   }

	   @Given("^User navigates to Gate operator systems$")
	   public void user_navigates_to_Gate_operator_systems() throws Throwable {
		   page.navigate(appurlPLP+"c/gates");
	   }

	   @Given("^User navigates to Access Control systems$")
	   public void user_navigates_to_Access_Control_systems() throws Throwable {
		   page.navigate(appurlPLP+"c/access");
	   }

	   @Given("^User navigates to All accessories$")
	   public void user_navigates_to_All_accessories() throws Throwable {
		   page.navigate(appurlPLP+"c/accessories");
	   }

	   @Given("^User navigates to favorite products$")
	   public void user_navigates_to_favorite_products() throws Throwable {
		   page.navigate(appurlPLP+"favorite-products");
	   }
}
