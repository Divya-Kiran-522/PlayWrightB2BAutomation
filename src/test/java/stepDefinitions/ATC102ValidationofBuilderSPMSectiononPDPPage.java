package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import pageObjects.PDPPage;

public class ATC102ValidationofBuilderSPMSectiononPDPPage extends BaseClass {
    PDPPage pdpPage = PageFactory.initElements(driver, PDPPage.class);

    @Then("^User verifies BuilderSPM section for product$")
    public void user_verifies_BuilderSPM_section_for_product() throws Throwable {

        isElementDisplayed(pdpPage.ProductTitle, true);
        isElementDisplayed(pdpPage.ProductSummary, true);
        isElementDisplayed(pdpPage.ProductThumbnailImage, true);
        isElementDisplayed(pdpPage.ProductHeroImage, true);
        isElementDisplayed(pdpPage.ListPrice, true);
        isElementDisplayed(pdpPage.SpecialContract, true);
        isElementDisplayed(pdpPage.UnitPrice, true);
        isElementDisplayed(pdpPage.TotalPrice, true);
        isElementDisplayed(pdpPage.qtyInput, true);
        isElementDisplayed(pdpPage.EndUser, true);
        isElementDisplayed(pdpPage.ExpirationDate, true);
        isElementDisplayed(pdpPage.ApporvedQTY, true);
        isElementDisplayed(pdpPage.RemainingQTY, true);
        isElementDisplayed(pdpPage.OrderedQTY, true);
        isElementDisplayed(pdpPage.OrderedQTY1, true);
        isElementDisplayed(pdpPage.SubtotalQTY, true);
        isElementDisplayed(pdpPage.SubtotalQTYTotal, true);
        isElementDisplayed(pdpPage.ItemTotal, true);
        isElementDisplayed(pdpPage.ItemTotalPrice, true);
        isElementDisplayed(pdpPage.SPMListPriceText, true);
        isElementDisplayed(pdpPage.SPMAddToCartCTA, true);

    }
}