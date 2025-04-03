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

    @Then("^Configure T product section of CDO PDP Page$")
    public void configure_T_product_section_of_CDO_PDP_Page() throws Throwable {
        isElementDisplayed(pdpPage.TProductVoltage,true);
        jsClick(pdpPage.TProductVoltage);
        Thread.sleep(1000);
        jsClick(pdpPage.THorsePower);
        Thread.sleep(1000);
        jsClick(pdpPage.TDampEnv);
        Thread.sleep(1000);
        jsClick(pdpPage.TSafteyDeviceDD);
        jsClick(pdpPage.TSafteyDeviceDDVal);
        Thread.sleep(1000);
        ScrollToElement(pdpPage.TDoorHeightDD);
        jsClick(pdpPage.TDoorHeightDD);
        Thread.sleep(1000);
        jsClick(pdpPage.TDoorHeightDDVal);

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


    @Then("^Configure J product section of CDO PDP Page$")
    public void configure_J_product_section_of_CDO_PDP_Page() throws Throwable {
        jsClick(pdpPage.TVoltagePhaseLabel3);
        Thread.sleep(2000);
        jsClick(pdpPage.THorsePowerLabel3);
        Thread.sleep(2000);
        Thread.sleep(2000);
        jsClick(pdpPage.CDORollingButton);
        Thread.sleep(2000);
        ScrollToElement(pdpPage.JDoorHeightDD);
        jsClick(pdpPage.JDoorHeightDD);
        jsClick(pdpPage.JDoorHeightDDVal);
        Thread.sleep(2000);
        jsClick(pdpPage.JKeywaySizeDD);
        jsClick(pdpPage.JKeywaySizeDDVal);
        Thread.sleep(1000);
        jsClick(pdpPage.JShaftSizeDD);
        jsClick(pdpPage.JShaftSizeDDVal);
        Thread.sleep(3000);
        jsClick(pdpPage.JSafteyDeviceDD);
        jsClick(pdpPage.JSafteyDeviceDDVal);
        Thread.sleep(1000);


    }

}