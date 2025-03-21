package stepDefinitions;

import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import pageObjects.PDPPage;

public class ATC123ValidationofMaxumCDOProductandOrderProcessing extends BaseClass {
    PDPPage pdpPage = PageFactory.initElements(driver, PDPPage.class);
    Actions action = new Actions(driver);


    @Then("^Configure MAXUM product section of CDO PDP Page$")
    public void configure_MAXUM_product_section_of_CDO_PDP_Page() throws Throwable {
        isElementDisplayed(pdpPage.MAXUMVOltage,true);
        jsClick(pdpPage.MAXUMVOltage);
        jsClick(pdpPage.MAXUMDuty);
        jsClick(pdpPage.MAXUMDoorWeight);
        Thread.sleep(3000);
        action.moveToElement(pdpPage.MAXUMDoorHeightDD).click(pdpPage.MAXUMDoorHeight);
    }


    @Then("^Configure JDCMAXUM product section of CDO PDP Page$")
    public void configure_JDCMAXUM_product_section_of_CDO_PDP_Page() throws Throwable {
        isElementDisplayed(pdpPage.MAXUMVOltage,true);
        jsClick(pdpPage.MAXUMVOltage);
        jsClick(pdpPage.MAXUMJDCDriveShaftLength);
        Thread.sleep(3000);
        jsClick(pdpPage.MAXUMJDCDoorType);
        jsClick(pdpPage.MAXUMJDCDoorSUBType);

    }

    @Then("^Configure JHDCMAXUM product section of CDO PDP Page$")
    public void configure_JHDCMAXUM_product_section_of_CDO_PDP_Page() throws Throwable {
        isElementDisplayed(pdpPage.MAXUMVOltage,true);
        jsClick(pdpPage.MAXUMVOltage);
        jsClick(pdpPage.MAXUMDuty);
        jsClick(pdpPage.MAXUMDoorWeight);
        jsClick(pdpPage.MAXUMJDCDriveShaftLength);
        Thread.sleep(3000);

    }

}