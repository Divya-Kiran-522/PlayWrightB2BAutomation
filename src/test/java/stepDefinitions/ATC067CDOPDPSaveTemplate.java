package stepDefinitions;

import java.util.Random;

import org.junit.Assert;

import baseClass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.PDPPage;

public class ATC067CDOPDPSaveTemplate extends BaseClass {
	PDPPage pdpPage = new PDPPage();
	Random rnd = new Random();
    int templatenumber = rnd.nextInt(999999);

	String MyTemplateName = "HProducttemplate"+templatenumber;
    String HMyTemplateName = "HProducttemplate"+templatenumber;
	String JMyTemplateName = "JProducttemplate"+templatenumber;
	String TMyTemplateName = "TProducttemplate"+templatenumber;

	@Given("^Click on Save template in CDO PDP page$")
	public void click_on_Save_template_in_CDO_PDP_page() throws Throwable {
	    jsClick(pdpPage.TemplateSaveButton);
	    page.waitForTimeout(1000);
	}

	@Given("^Fill details in Save template form and click on Save$")
	public void fill_details_in_Save_template_form_and_click_on_Save() throws Throwable {
	    isElementDisplayed(pdpPage.SaveTemplatereqLabel, true);
	    isElementDisplayed(pdpPage.SaveTemplateHeading,true);
	    sendKeys(pdpPage.SaveTemplateTB, HMyTemplateName);
	    sendKeys(pdpPage.SaveTemplateNotesTB, "Automation user entering text");
	    isElementDisplayed(pdpPage.SaveTemplateCancelButton, true);
	    jsClick(pdpPage.SaveTemplateSaveButton);
	}

	@Given("^Save H Product template form and click on Save$")
	public void save_H_Product_template_form_and_click_on_Save() throws Throwable {
		isElementDisplayed(pdpPage.SaveTemplatereqLabel, true);
		isElementDisplayed(pdpPage.SaveTemplateHeading,true);
		sendKeys(pdpPage.SaveTemplateTB, HMyTemplateName);
		sendKeys(pdpPage.SaveTemplateNotesTB, "H Product Automation user entering text");
		isElementDisplayed(pdpPage.SaveTemplateCancelButton, true);
		jsClick(pdpPage.SaveTemplateSaveButton);
	}

	@Given("^Save T Product template form and click on Save$")
	public void save_T_Product_template_form_and_click_on_Save() throws Throwable {
		isElementDisplayed(pdpPage.SaveTemplatereqLabel, true);
		isElementDisplayed(pdpPage.SaveTemplateHeading,true);
		sendKeys(pdpPage.SaveTemplateTB, TMyTemplateName);
		sendKeys(pdpPage.SaveTemplateNotesTB, "T Product Automation user entering text");
		isElementDisplayed(pdpPage.SaveTemplateCancelButton, true);
		jsClick(pdpPage.SaveTemplateSaveButton);
	}

	@Given("^Save J Product template form and click on Save$")
	public void save_J_Product_template_form_and_click_on_Save() throws Throwable {
		isElementDisplayed(pdpPage.SaveTemplatereqLabel, true);
		isElementDisplayed(pdpPage.SaveTemplateHeading,true);
		sendKeys(pdpPage.SaveTemplateTB, JMyTemplateName);
		sendKeys(pdpPage.SaveTemplateNotesTB, "T Product Automation user entering text");
		isElementDisplayed(pdpPage.SaveTemplateCancelButton, true);
		jsClick(pdpPage.SaveTemplateSaveButton);
	}


	@Given("^verify success toast message in CDO PDP Page$")
	public void verify_success_toast_message_in_CDO_PDP_Page() throws Throwable {
	    isElementDisplayed(pdpPage.TemplateToastMsg, true);
	}

	@Given("^Navigate to My templates and verify template created successfully$")
	public void navigate_to_My_templates_and_verify_template_created_successfully() throws Throwable {
		page.navigate(configFileReader.getApplicationUrl()+"my-company/account-product-config-templates");
		isElementDisplayed("//h3[contains(text(),'"+MyTemplateName+"')]", true);
		try {
			explicitWaitVisible(page.locator("xpath=//h3[contains(text(),'"+MyTemplateName+"')]//parent::div//div[@class='p3-templates__template-head']//button"));
			page.evaluate("el => el.click()", page.locator("xpath=//h3[contains(text(),'"+MyTemplateName+"')]//parent::div//div[@class='p3-templates__template-head']//button"));
			pageLoadTimeout();
		} catch (Exception e) {
			e.printStackTrace();
			Assert.assertTrue("Element Not Found" + page.locator("xpath=//h3[contains(text(),'"+MyTemplateName+"')]//parent::div//div[@class='p3-templates__template-head']//button") + "| Error - " + e,false);
		}
		isElementDisplayed("//div[contains(text(),'Template(s):')]", true);
	}
}
