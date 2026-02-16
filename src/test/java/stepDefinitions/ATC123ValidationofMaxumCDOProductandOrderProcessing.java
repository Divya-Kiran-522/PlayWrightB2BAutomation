package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Then;
import pageObjects.PDPPage;

public class ATC123ValidationofMaxumCDOProductandOrderProcessing extends BaseClass {
    PDPPage pdpPage = new PDPPage();
    @Then("^Configure MAXUM product section of CDO PDP Page$")
    public void configure_MAXUM_product_section_of_CDO_PDP_Page() throws Throwable {
        isElementDisplayed(pdpPage.MAXUMVOltage,true);
        jsClick(pdpPage.MAXUMVOltage);
        jsClick(pdpPage.MAXUMDuty);
        jsClick(pdpPage.MAXUMDoorWeight);
        page.waitForTimeout(3000);
        elementHover(pdpPage.MAXUMDoorHeightDD);
        pdpPage.MAXUMDoorHeight.click();
    }


    @Then("^Configure JDCMAXUM product section of CDO PDP Page$")
    public void configure_JDCMAXUM_product_section_of_CDO_PDP_Page() throws Throwable {
        isElementDisplayed(pdpPage.MAXUMVOltage,true);
        jsClick(pdpPage.MAXUMVOltage);
        jsClick(pdpPage.MAXUMJDCDriveShaftLength);
        page.waitForTimeout(3000);
        jsClick(pdpPage.MAXUMJDCDoorType);
        jsClick(pdpPage.MAXUMJDCDoorSUBType);

    }

    @Then("^Configure T product section of CDO PDP Page$")
    public void configure_T_product_section_of_CDO_PDP_Page() throws Throwable {
        isElementDisplayed(pdpPage.TProductVoltage,true);
        jsClick(pdpPage.TProductVoltage);
        page.waitForTimeout(1000);
        jsClick(pdpPage.THorsePower);
        page.waitForTimeout(1000);
        jsClick(pdpPage.TDampEnv);
        page.waitForTimeout(1000);
        jsClick(pdpPage.TSafteyDeviceDD);
        jsClick(pdpPage.TSafteyDeviceDDVal);
        page.waitForTimeout(1000);
        ScrollToElement(pdpPage.TDoorHeightDD);
        jsClick(pdpPage.TDoorHeightDD);
        page.waitForTimeout(1000);
        jsClick(pdpPage.TDoorHeightDDVal);

    }



    @Then("^Configure JHDCMAXUM product section of CDO PDP Page$")
    public void configure_JHDCMAXUM_product_section_of_CDO_PDP_Page() throws Throwable {
        isElementDisplayed(pdpPage.MAXUMVOltage,true);
        jsClick(pdpPage.MAXUMVOltage);
        jsClick(pdpPage.MAXUMDuty);
        jsClick(pdpPage.MAXUMDoorWeight);
        jsClick(pdpPage.MAXUMJDCDriveShaftLength);
        page.waitForTimeout(3000);

    }


    @Then("^Configure J product section of CDO PDP Page$")
    public void configure_J_product_section_of_CDO_PDP_Page() throws Throwable {
        jsClick(pdpPage.TVoltagePhaseLabel3);
        page.waitForTimeout(2000);
        jsClick(pdpPage.THorsePowerLabel3);
        page.waitForTimeout(2000);
        page.waitForTimeout(2000);
        jsClick(pdpPage.CDORollingButton);
        page.waitForTimeout(2000);
        ScrollToElement(pdpPage.JDoorHeightDD);
        jsClick(pdpPage.JDoorHeightDD);
        jsClick(pdpPage.JDoorHeightDDVal);
        page.waitForTimeout(2000);
        jsClick(pdpPage.JKeywaySizeDD);
        jsClick(pdpPage.JKeywaySizeDDVal);
        page.waitForTimeout(1000);
        jsClick(pdpPage.JShaftSizeDD);
        jsClick(pdpPage.JShaftSizeDDVal);
        page.waitForTimeout(3000);
        jsClick(pdpPage.JSafteyDeviceDD);
        jsClick(pdpPage.JSafteyDeviceDDVal);
        page.waitForTimeout(1000);


    }

}
