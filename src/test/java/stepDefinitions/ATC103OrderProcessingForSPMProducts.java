package stepDefinitions;


import baseClass.BaseClass;
import io.cucumber.java.en.Then;
import pageObjects.CartPage;
import pageObjects.MiniCartFlyerPage;
import pageObjects.PDPPage;

public class ATC103OrderProcessingForSPMProducts extends BaseClass {

    PDPPage pdpPage = new PDPPage();
    CartPage cartPage = new CartPage();
    MiniCartFlyerPage miniCartFlyerPage = new MiniCartFlyerPage();

    @Then("^User selects Special Contract on GDO product$")
    public void user_selects_Special_Contract_on_GDO_product() throws Throwable {
        isElementDisplayed(pdpPage.SPMProductQTYBox,true);
        clear(pdpPage.SPMProductQTYBox);
        page.waitForTimeout(5000);
        sendKeys(pdpPage.SPMProductQTYBox,"1");
        isElementDisplayed(pdpPage.SPMSpecialCTOrderedQTY, true);
        clear(pdpPage.SPMSpecialCTOrderedQTY);
        page.waitForTimeout(5000);
        sendKeys(pdpPage.SPMSpecialCTOrderedQTY,"1");
        page.waitForTimeout(5000);
    }

    @Then("^User selects Rails Special Contract on GDO product$")
    public void user_selects_Rails_Special_Contract_on_GDO_product() throws Throwable {
        isElementDisplayed(pdpPage.RailsSPMProductQTYBox,true);
        clear(pdpPage.RailsSPMProductQTYBox);
        page.waitForTimeout(5000);
        sendKeys(pdpPage.RailsSPMProductQTYBox,"1");
        /*isElementDisplayed(pdpPage.SPMOrderedQTY, true);
        clear(pdpPage.SPMOrderedQTY);
        page.waitForTimeout(5000);
        sendKeys(pdpPage.SPMOrderedQTY,"1");
        page.waitForTimeout(5000);1*/

    }

    @Then("^User selects Special Contract on GDO product without Rails$")
    public void user_selects_Special_Contract_on_GDO_product_without_Rails() throws Throwable {
        isElementDisplayed(pdpPage.SPMProductQTYBox,true);
        clear(pdpPage.SPMProductQTYBox);
        page.waitForTimeout(5000);
        sendKeys(pdpPage.SPMProductQTYBox,"1");
        isElementDisplayed(pdpPage.SPMSpecialCTOrderedQTY, true);
        clear(pdpPage.SPMSpecialCTOrderedQTY);
        page.waitForTimeout(5000);
        sendKeys(pdpPage.SPMSpecialCTOrderedQTY,"1");
        page.waitForTimeout(5000);

    }

    @Then("^User clicks on Add to Cart CTA$")
    public void user_clicks_on_Add_to_Cart_CTA() throws Throwable {

        ScrollToElement(pdpPage.ProductAddToCartCTA);
        page.waitForTimeout(5000);
        jsClick(pdpPage.SPMAddToCartCTA);



    }

    @Then("^User clicks on Checkout button on Add to Cart Popup$")
    public void user_clicks_on_Checkout_button_on_Add_to_Cart_Popup() throws Throwable {
        page.waitForTimeout(4000);
        ScrollToElement(pdpPage.SPMCheckoutPopupCTA);
        page.waitForTimeout(4000);
        jsClick(pdpPage.SPMCheckoutPopupCTA);
        page.reload();
        page.waitForTimeout(2000);
        jsClick(miniCartFlyerPage.MiniCartFlyerIcon);
        page.waitForTimeout(2000);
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
        page.waitForTimeout(2000);
        sendKeys(pdpPage.SPMProductQTYBox,"1");
        isElementDisplayed(pdpPage.SPMSpecialCTOrderedQTY, true);
        clear(pdpPage.SPMSpecialCTOrderedQTY);
        page.waitForTimeout(2000);
        sendKeys(pdpPage.SPMSpecialCTOrderedQTY,"1");
        page.waitForTimeout(4000);

    }

}
