package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import pageObjects.PDPPage;

import java.util.List;

public class ATC104ValidationofRailsProductonPDPPageforCAUser extends BaseClass {
    PDPPage pdpPage = PageFactory.initElements(driver, PDPPage.class);

    @Then("^User verifies BuilderSPM section for product with rails$")
    public void user_verifies_BuilderSPM_section_for_product_with_rails() throws Throwable {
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
        //isElementDisplayed("//header/div[2]/div[2]/div[1]/div[4]/div[1]/section[4]");
        isElementDisplayed(pdpPage.ItemTotal, true);
        isElementDisplayed(pdpPage.ItemTotalPrice, true);
        isElementDisplayed(pdpPage.SPMListPriceText, true);
        isElementDisplayed(pdpPage.HeadandRailsAddToCartCTA, true);
    }

    @Then("^User Validates Rails Section for above product$")
    public void user_Validates_Rails_Section_for_above_product() throws Throwable {
        By mySelector = By.xpath("//header/div[2]/div[2]/div[1]/div[4]/div[1]/section[4]");
        List<WebElement> myElements = driver.findElements(mySelector);
        for(WebElement e : myElements) {
            System.out.println(e.getText());
        }

    }

    @Then("^User verifies sticky navigation headers for rails product$")
    public void user_verifies_sticky_navigation_headers_for_rails_product() throws Throwable {
        isElementDisplayed(pdpPage.OverviewLink, true);
        isElementDisplayed(pdpPage.Descriptionlink, true);
        isElementDisplayed(pdpPage.Incentivelink, true);
        isElementDisplayed(pdpPage.specsandwarrlink, true);
        isElementDisplayed(pdpPage.Resourceslink, true);
        isElementDisplayed(pdpPage.PartsHeading, true);

    }
}