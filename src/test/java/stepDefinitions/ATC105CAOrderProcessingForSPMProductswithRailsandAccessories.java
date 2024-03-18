package stepDefinitions;


import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import pageObjects.CartPage;
import pageObjects.PDPPage;

import java.util.List;

public class ATC105CAOrderProcessingForSPMProductswithRailsandAccessories extends BaseClass {

    PDPPage pdpPage = PageFactory.initElements(driver, PDPPage.class);
    CartPage cartPage = PageFactory.initElements(driver, CartPage.class);


    @Then("^User selects rails on GDO product$")
    public void user_selects_rails_on_GDO_product() throws Throwable {
        isElementDisplayed(pdpPage.SPMRailsQTY, true);
        clear(pdpPage.SPMRailsQTY);
        Thread.sleep(2000);
        sendKeys(pdpPage.SPMRailsQTY,"2");

    }

    @Then("^User clicks on Add to Cart CTA for Rails product$")
    public void user_clicks_on_Add_to_Cart_CTA_for_Rails_product() throws Throwable {
        Thread.sleep(3000);
        jsClick(pdpPage.HeadandRailsAddToCartCTA);
    }

    @Then("^User Validates SPMRails Product on cart page$")
    public void user_Validates_SPMRails_Product_on_cart_page() throws Throwable {
        isElementDisplayed(cartPage.SPMContractMessage, true);
        isElementDisplayed(cartPage.SPMRailContractPriceText, true);
        isElementDisplayed(cartPage.SPMRailsContractPrice, true);
        isElementDisplayed(cartPage.SPMRailsMyPriceText, true);
        isElementDisplayed(cartPage.SPMRailsMYPrice, true);
        isElementDisplayed(cartPage.SPMRailsHeader, true);
        /*isElementDisplayed("//body/div[2]/form[1]/section[1]/main[1]/div[3]/div[1]/div[1]/ul[1]/li[1]/ul[1]/li[4]");
        By mySelector = By.xpath("//body/div[2]/form[1]/section[1]/main[1]/div[3]/div[1]/div[1]/ul[1]/li[1]/ul[1]/li[4]");
        List<WebElement> myElements = driver.findElements(mySelector);
        for(WebElement e : myElements) {
            System.out.println(e.getText());
        }*/
    }

}