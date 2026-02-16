package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class MyTemplatesPage extends BaseClass {

	public Locator PageTitle;
	public Locator Templatescount;
	public Locator MyTemplatesdesc;
	public Locator SelectButton;
	public Locator SelectCancelButton;
	public Locator SelectDeleteButton;
	public Locator TemplateCheckBox;
	public Locator TemplateName1;
	public Locator ProuctNameTemplate;
	public Locator CreatedLabel;
	public Locator DelButton1;
	public Locator ShowDetails;
	public Locator HideDetails;
	public Locator DetailTemplateName;
	public Locator DetailTemplateName1;
	public Locator DetailTemplateName2;

	public MyTemplatesPage() {
		PageTitle = page.locator("xpath=//h1[contains(text(),'My Templates')]");
		Templatescount = page.locator("xpath=//span[@class='p3-templates__amount']");
		MyTemplatesdesc = page.locator("xpath=//p[contains(text(),'Templates can be saved from product detail pages. Please visit the product details page of an operator family of your choice to configure and save your template')]");
		SelectButton = page.locator("xpath=//div[@class='p3-templates__heading']//button[contains(text(),'Select')]");
		SelectCancelButton = page.locator("xpath=//div[@class='p3-templates__heading-footer']//button[contains(text(),'Cancel')]");
		SelectDeleteButton = page.locator("xpath=//div[@class='p3-templates__heading-footer']//button[contains(text(),'Delete')]");
		TemplateCheckBox = page.locator("xpath=(//span[@class='p3-checkbox__checkmark'])[1]");
		TemplateName1 = page.locator("xpath=(//h3[@class='p3-templates__template-name'])[1]");
		ProuctNameTemplate = page.locator("xpath=(//h3[@class='p3-templates__template-name'])[1]//following-sibling::p");
		CreatedLabel = page.locator("xpath=(//div[@class='p3-templates__template-head'])[1]//span[contains(text(),'Created')]");
		DelButton1 = page.locator("xpath=(//div[@class='p3-templates__template-head'])[1]//button");
		ShowDetails = page.locator("xpath=(//div[@class='p3-templates__template-overview'])[1]//button[@class='p3-button__text p3-templates__template-toggle-details']//span[1]");
		HideDetails = page.locator("xpath=(//div[@class='p3-templates__template-overview'])[1]//button[@class='p3-button__text p3-templates__template-toggle-details']//span[2]");
		DetailTemplateName = page.locator("xpath=(//p[@class='p3-templates__template-details-text'])[1]");
		DetailTemplateName1 = page.locator("xpath=(//ul[@class='p3-templates__template-details-table'])[1]//li[1]");
		DetailTemplateName2 = page.locator("xpath=(//ul[@class='p3-templates__template-details-table'])[1]//li[2]");
	}
}
