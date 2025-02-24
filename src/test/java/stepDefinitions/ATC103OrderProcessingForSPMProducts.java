package stepDefinitions;


import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import org.openqa.selenium.support.PageFactory;
import pageObjects.CartPage;
import pageObjects.MiniCartFlyerPage;
import pageObjects.PDPPage;

public class ATC103OrderProcessingForSPMProducts extends BaseClass {

    PDPPage pdpPage = PageFactory.initElements(driver, PDPPage.class);
    CartPage cartPage = PageFactory.initElements(driver, CartPage.class);
    MiniCartFlyerPage miniCartFlyerPage = PageFactory.initElements(driver, MiniCartFlyerPage.class);

    @Then("^User selects Special Contract on GDO product$")
    public void user_selects_Special_Contract_on_GDO_product() throws Throwable {
        isElementDisplayed(pdpPage.SPMProductQTYBox,true);
        clear(pdpPage.SPMProductQTYBox);
        Thread.sleep(5000);
        sendKeys(pdpPage.SPMProductQTYBox,"1");
        isElementDisplayed(pdpPage.SPMSpecialCTOrderedQTY, true);
        clear(pdpPage.SPMSpecialCTOrderedQTY);
        Thread.sleep(5000);
        sendKeys(pdpPage.SPMSpecialCTOrderedQTY,"1");
        Thread.sleep(5000);
    }

    @Then("^User selects Rails Special Contract on GDO product$")
    public void user_selects_Rails_Special_Contract_on_GDO_product() throws Throwable {
        isElementDisplayed(pdpPage.RailsSPMProductQTYBox,true);
        clear(pdpPage.RailsSPMProductQTYBox);
        Thread.sleep(5000);
        sendKeys(pdpPage.RailsSPMProductQTYBox,"1");
        /*isElementDisplayed(pdpPage.SPMOrderedQTY, true);
        clear(pdpPage.SPMOrderedQTY);
        Thread.sleep(5000);
        sendKeys(pdpPage.SPMOrderedQTY,"1");
        Thread.sleep(5000);1*/

    }

    @Then("^User selects Special Contract on GDO product without Rails$")
    public void user_selects_Special_Contract_on_GDO_product_without_Rails() throws Throwable {
        isElementDisplayed(pdpPage.SPMProductQTYBox,true);
        clear(pdpPage.SPMProductQTYBox);
        Thread.sleep(5000);
        sendKeys(pdpPage.SPMProductQTYBox,"1");
        isElementDisplayed(pdpPage.SPMSpecialCTOrderedQTY, true);
        clear(pdpPage.SPMSpecialCTOrderedQTY);
        Thread.sleep(5000);
        sendKeys(pdpPage.SPMSpecialCTOrderedQTY,"1");
        Thread.sleep(5000);

    }

    @Then("^User clicks on Add to Cart CTA$")
    public void user_clicks_on_Add_to_Cart_CTA() throws Throwable {

        ScrollToElement(pdpPage.ProductAddToCartCTA);
        Thread.sleep(5000);
        jsClick(pdpPage.SPMAddToCartCTA);



    }

    @Then("^User clicks on Checkout button on Add to Cart Popup$")
    public void user_clicks_on_Checkout_button_on_Add_to_Cart_Popup() throws Throwable {
        Thread.sleep(4000);
        ScrollToElement(pdpPage.SPMCheckoutPopupCTA);
        Thread.sleep(4000);
        jsClick(pdpPage.SPMCheckoutPopupCTA);
        driver.navigate().refresh();
        Thread.sleep(2000);
        jsClick(miniCartFlyerPage.MiniCartFlyerIcon);
        Thread.sleep(2000);
        jsClick(miniCartFlyerPage.MiniCartFlyerCheckout);



    }

    @Then("^User Validates SPM Product on cart page$")
    public void user_Validates_SPM_Product_on_cart_page() throws Throwable {
        isElementDisplayed(cartPage.SPMContractMessage, true);
        //isElementDisplayed(cartPage.SPMContractPriceText, true);

        //isElementDisplayed(cartPage.SPMMyPriceText, true);
        //isElementDisplayed(cartPage.SPMRailsMYPrice, true);
    }

    @Then("^User selects Special Contract on Accessories product$")
    public void user_selects_Special_Contract_on_Accessories_product() throws Throwable {
        isElementDisplayed(pdpPage.SPMProductQTYBox,true);
        clear(pdpPage.SPMProductQTYBox);
        Thread.sleep(2000);
        sendKeys(pdpPage.SPMProductQTYBox,"1");
        isElementDisplayed(pdpPage.SPMSpecialCTOrderedQTY, true);
        clear(pdpPage.SPMSpecialCTOrderedQTY);
        Thread.sleep(2000);
        sendKeys(pdpPage.SPMSpecialCTOrderedQTY,"1");
        Thread.sleep(4000);

    }

}