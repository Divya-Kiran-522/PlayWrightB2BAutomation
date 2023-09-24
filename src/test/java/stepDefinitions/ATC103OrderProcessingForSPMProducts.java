package stepDefinitions;


import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import org.openqa.selenium.support.PageFactory;
import pageObjects.CartPage;
import pageObjects.PDPPage;

public class ATC103OrderProcessingForSPMProducts extends BaseClass {

    PDPPage pdpPage = PageFactory.initElements(driver, PDPPage.class);
    CartPage cartPage = PageFactory.initElements(driver, CartPage.class);

    @Then("^User selects Special Contract on GDO product$")
    public void user_selects_Special_Contract_on_GDO_product() throws Throwable {
        isElementDisplayed(pdpPage.ProductQTYBox,true);
        clear(pdpPage.ProductQTYBox);
        Thread.sleep(2000);
        sendKeys(pdpPage.ProductQTYBox,"1");
        isElementDisplayed(pdpPage.OrderedQTY1, true);
        clear(pdpPage.OrderedQTY1);
        Thread.sleep(2000);
        sendKeys(pdpPage.OrderedQTY1,"1");
        Thread.sleep(2000);
    }
    @Then("^User clicks on Add to Cart CTA$")
    public void user_clicks_on_Add_to_Cart_CTA() throws Throwable {
        Thread.sleep(5000);
        ScrollToElement(pdpPage.SPMAddToCartCTA);
        click(pdpPage.SPMAddToCartCTA);

    }

    @Then("^User clicks on Checkout button on Add to Cart Popup$")
    public void user_clicks_on_Checkout_button_on_Add_to_Cart_Popup() throws Throwable {
      Thread.sleep(4000);
      click(pdpPage.SPMCheckoutPopupCTA);

    }

    @Then("^User Validates SPM Product on cart page$")
    public void user_Validates_SPM_Product_on_cart_page() throws Throwable {
        isElementDisplayed(cartPage.SPMContractMessage, true);
        isElementDisplayed(cartPage.SPMContractPriceText, true);
        isElementDisplayed(cartPage.SPMRailsContractPrice, true);
        isElementDisplayed(cartPage.SPMMyPriceText, true);
        //isElementDisplayed(cartPage.SPMRailsMYPrice, true);
    }

    @Then("^User selects Special Contract on Accessories product$")
    public void user_selects_Special_Contract_on_Accessories_product() throws Throwable {
        isElementDisplayed(pdpPage.ProductQTYBox,true);
        clear(pdpPage.ProductQTYBox);
        Thread.sleep(2000);
        sendKeys(pdpPage.ProductQTYBox,"1");
        isElementDisplayed(pdpPage.DiscountOrderedQTY2, true);
        clear(pdpPage.DiscountOrderedQTY2);
        Thread.sleep(2000);
        sendKeys(pdpPage.DiscountOrderedQTY2,"1");
        Thread.sleep(4000);
        ScrollToElement(pdpPage.SPMAddToCartCTA);
        jsClick(pdpPage.SPMAddToCartCTA);

    }

}