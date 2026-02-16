package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class OrderHistoryDetailsPage extends BaseClass {

	public Locator OrderDetailsOrderNumberTitle;
	public Locator OrderStatus;
	public Locator OrderHistoryLink;
	public Locator OrderedDateText;
	public Locator ReorderLink;
	public Locator DeliveryAddressTitle;
	public Locator InvoiceTitle;
	public Locator DeliveryMethodsVal;
	public Locator OrderDetailProductCardTitle;
	public Locator OrderDetailOrShippedQTYTitle;
	public Locator OrderDetailsCardProductNameLink;
	public Locator OrderDetailsProductSummary;
	public Locator OrderDetailsPriceTitle;
	public Locator NoOrderDetailsPriceTitle;
	public Locator QTYRequestedAttributeVal;
	public Locator QTYShippedAttribute;
	public Locator QTYShippedAttributeVal;
	public Locator EachProdPriceAttribute;
	public Locator EachProdPriceAttributeVal;
	public Locator OrderHistoryDetailJobeNameTitel;
	public Locator JobeNameAttributeVal;
	public Locator TotProdPriceAttributeVal;
	public Locator ReturnItemsLink;
	public Locator OrderDetailPageItems;
	public Locator OrderDetailPageTitle;
	public Locator EstShiptodate;

	public OrderHistoryDetailsPage() {
		OrderDetailsOrderNumberTitle = page.locator("xpath=//h1[contains(text(),'Order #')]");
		OrderStatus = page.locator("xpath=//body/div[2]/div[4]/div[1]/div[1]/div[2]/div[2]");
		OrderHistoryLink = page.locator("xpath=//a[@class='p3-link__secondary p3-text__blue p3-page-order-shipment-details__header--link-back']");
		OrderedDateText = page.locator("xpath=//body/div[2]/div[4]/div[1]/div[1]/div[3]/div[1]/div[1]/div[1]");
		ReorderLink = page.locator("#reorderButton");
		DeliveryAddressTitle = page.locator("xpath=//body/div[2]/div[4]/div[1]/div[1]/div[3]/div[1]/div[3]");
		InvoiceTitle = page.locator("xpath=//h4[contains(text(),'Invoice(s)')]");
		DeliveryMethodsVal = page.locator("xpath=//body/div[2]/div[4]/div[1]/div[1]/div[3]/div[1]/div[4]/div[1]");
		OrderDetailProductCardTitle = page.locator("xpath=(//div[@class='p3-page-order-history__order-item'][normalize-space()='Product'])[1]");
		OrderDetailOrShippedQTYTitle = page.locator("xpath=(//div[@class='p3-page-order-history__order-item center'])[1]");
		OrderDetailsCardProductNameLink = page.locator("xpath=/html[1]/body[1]/div[2]/div[4]/div[1]/section[1]/div[3]/div[2]/a[1]");
		OrderDetailsProductSummary = page.locator("xpath=/html[1]/body[1]/div[2]/div[4]/div[1]/section[1]/div[3]/div[2]/div[1]/div[1]");
		OrderDetailsPriceTitle = page.locator("xpath=(//div[@class='p3-page-order-history__order-item'][normalize-space()='Price'])[1]");
		NoOrderDetailsPriceTitle = page.locator("xpath=(//div[@class='p3-page-order-history__order-item'][normalize-space()='Price'])[1]");
		QTYRequestedAttributeVal = page.locator("xpath=((//ul[@class='p3-page-order-details__items-list'])[1]//span[contains(text(),'QTY Requested:')]//following-sibling::span)[1]");
		QTYShippedAttribute = page.locator("xpath=//body/div[2]/div[4]/div[1]/section[1]/div[3]/div[2]/div[3]");
		QTYShippedAttributeVal = page.locator("xpath=((//ul[@class='p3-page-order-details__items-list'])[1]//span[contains(text(),'QTY Shipped:')]//following-sibling::span)[1]");
		EachProdPriceAttribute = page.locator("xpath=((//ul[@class='p3-page-order-details__items-list'])[1]//span[contains(text(),'Price EA:')])[1]");
		EachProdPriceAttributeVal = page.locator("xpath=//body/div[2]/div[4]/div[1]/section[1]/div[3]/div[4]/div[2]");
		OrderHistoryDetailJobeNameTitel = page.locator("xpath=(//div[@class='p3-page-order-history__order-item'])[2]");
		JobeNameAttributeVal = page.locator("xpath=(//div[@class='p3-page-order-details__items-list'][1]//span[@class='p3-page-order-details__items-item-col p3-page-order-details__text-normal p3-text__neutral-4'][2][1])");
		TotProdPriceAttributeVal = page.locator("xpath=//body[1]/div[2]/div[4]/div[1]/section[1]/div[3]/div[4]/div[1]");
		ReturnItemsLink = page.locator("xpath=//body/div[@id='tealiumCustomEvent']/div[1]/section[1]/main[1]/div[1]/ul[1]/li[1]/div[2]/div[1]/div[2]/a[1]");
		OrderDetailPageItems = page.locator("xpath=//h2[contains(text(),'Items')]");
		OrderDetailPageTitle = page.locator("xpath=//ul[@class='p3-page-order-history__orders']//li[1]");
		EstShiptodate = page.locator("xpath=//div[@class='p3-page-order-details__est_ship'][1]");
	}
}
