package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class OrderManagementPage extends BaseClass {

	public Locator OrderManagementTitle;
	public Locator OrderManagementSavedCartLink;
	public Locator OrderManagementOrderHistoryLink;
	public Locator OrderHistoryCustomerDesc;
	public Locator WarrantyClaimsHeaderText;
	public Locator WarrantyClaimLink;
	public Locator OrderManagementSubmitClaimLink;
	public Locator OrderManagementRGASubmissionPageLink;
	public Locator ReturnHistoryCustCareDesc;
	public Locator ReturnItemsLink;
	public Locator ReturnHistoryLink;
	public Locator SavedCartLink;
	public Locator SavedCartDesc;
	public Locator MyTemplatesLink;
	public Locator MyTemplatesDesc;

	public OrderManagementPage() {
		OrderManagementTitle = page.locator("xpath=//h1[text()='Order Management']");
		OrderManagementSavedCartLink = page.locator("xpath=//a[text()='Saved Carts']");
		OrderManagementOrderHistoryLink = page.locator("xpath=//div[@class='col-md-6 col-xs-12 border marright']//a[normalize-space()='Order History']");
		OrderHistoryCustomerDesc = page.locator("xpath=//p[contains(text(),'Please contact Customer Care at (800) 323-2276 for any orders older than 120 days.')]");
		WarrantyClaimsHeaderText = page.locator("xpath=//p[contains(text(),'Warranty Claims')]");
		WarrantyClaimLink = page.locator("xpath=//a[contains(text(),'Submit claim')]");
		OrderManagementSubmitClaimLink = page.locator("xpath=//a[text()='Submit claim']");
		OrderManagementRGASubmissionPageLink = page.locator("xpath=//a[text()='Return to RGA Submission Page']");
		ReturnHistoryCustCareDesc = page.locator("xpath=//p[contains(text(),'Please contact Customer Care at (800) 323-2276 for any returns older than 120 days.')]");
		ReturnItemsLink = page.locator("xpath=//a[contains(text(),'Return items')]");
		ReturnHistoryLink = page.locator("xpath=//a[contains(text(),'Return history')]");
		SavedCartLink = page.locator("xpath=//a[contains(text(),'Saved Carts')]");
		SavedCartDesc = page.locator("xpath=//p[contains(text(),'Save your carts for future use.')]");
		MyTemplatesLink = page.locator("xpath=//a[contains(text(),'My Templates')]");
		MyTemplatesDesc = page.locator("xpath=//p[contains(text(),'Save your carts for future use.')]");
	}
}
