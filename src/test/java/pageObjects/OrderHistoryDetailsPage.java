package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseClass.BaseClass;

public class OrderHistoryDetailsPage extends BaseClass{
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(how = How.XPATH, using = "//h1[contains(text(),'Order #')]")
	public WebElement OrderDetailsOrderNumberTitle;
	
	@FindBy(how = How.XPATH, using = "//body/div[2]/div[4]/div[1]/div[1]/div[2]/div[2]")
	public WebElement OrderStatus;
	
	@FindBy(how = How.XPATH, using = "//a[@class='p3-link__secondary p3-text__blue p3-page-order-shipment-details__header--link-back']")
	public WebElement OrderHistoryLink;
	
	@FindBy(how = How.XPATH, using = "//body/div[2]/div[4]/div[1]/div[1]/div[3]/div[1]/div[1]/div[1]")
	public WebElement OrderedDateText;
	
	@FindBy(how = How.ID, using = "reorderButton")
	public WebElement ReorderLink;
	
	@FindBy(how = How.XPATH, using = "//body/div[2]/div[4]/div[1]/div[1]/div[3]/div[1]/div[3]")
	public WebElement DeliveryAddressTitle;
	
	@FindBy(how = How.XPATH, using = "//h4[contains(text(),'Invoice(s)')]")
	public WebElement InvoiceTitle;
	
	@FindBy(how = How.XPATH, using = "//body/div[2]/div[4]/div[1]/div[1]/div[3]/div[1]/div[4]/div[1]")
	public WebElement DeliveryMethodsVal;
	
	@FindBy(how = How.XPATH, using = "(//div[@class='p3-page-order-history__order-item'][normalize-space()='Product'])[1]")
	public WebElement OrderDetailProductCardTitle;

	//div[@id='expanded-wrapper-55882516']//div[@class='p3-page-order-history__order-row--header p3-page-order-history__text-bold p3-page-order-history__view-mode--all']//div[@class='p3-page-order-history__order-item center']

	@FindBy(how = How.XPATH, using = "(//div[@class='p3-page-order-history__order-item center'])[1]")
	public WebElement OrderDetailOrShippedQTYTitle;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[2]/div[4]/div[1]/section[1]/div[3]/div[2]/a[1]")
	public WebElement OrderDetailsCardProductNameLink;
	
	@FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[2]/div[4]/div[1]/section[1]/div[3]/div[2]/div[1]/div[1]")
	public WebElement OrderDetailsProductSummary;
	
	@FindBy(how = How.XPATH, using = "(//div[@class='p3-page-order-history__order-item'][normalize-space()='Price'])[1]")
	public WebElement OrderDetailsPriceTitle;

	@FindBy(how = How.XPATH, using = "(//div[@class='p3-page-order-history__order-item'][normalize-space()='Price'])[1]")
	public WebElement NoOrderDetailsPriceTitle;
	
	@FindBy(how = How.XPATH, using = "((//ul[@class='p3-page-order-details__items-list'])[1]//span[contains(text(),'QTY Requested:')]//following-sibling::span)[1]")
	public WebElement QTYRequestedAttributeVal;
	
	@FindBy(how = How.XPATH, using = "//body/div[2]/div[4]/div[1]/section[1]/div[3]/div[2]/div[3]")
	public WebElement QTYShippedAttribute;
	
	@FindBy(how = How.XPATH, using = "((//ul[@class='p3-page-order-details__items-list'])[1]//span[contains(text(),'QTY Shipped:')]//following-sibling::span)[1]")
	public WebElement QTYShippedAttributeVal;
	
	@FindBy(how = How.XPATH, using = "((//ul[@class='p3-page-order-details__items-list'])[1]//span[contains(text(),'Price EA:')])[1]")
	public WebElement EachProdPriceAttribute;
	
	@FindBy(how = How.XPATH, using = "//body/div[2]/div[4]/div[1]/section[1]/div[3]/div[4]/div[2]")
	public WebElement EachProdPriceAttributeVal;
	
	@FindBy(how = How.XPATH, using = "(//div[@class='p3-page-order-history__order-item'])[2]")
	public WebElement OrderHistoryDetailJobeNameTitel;
	@FindBy(how = How.XPATH, using = "(//div[@class='p3-page-order-details__items-list'][1]//span[@class='p3-page-order-details__items-item-col p3-page-order-details__text-normal p3-text__neutral-4'][2][1])")
	public WebElement JobeNameAttributeVal;
	
	@FindBy(how = How.XPATH, using = "//body[1]/div[2]/div[4]/div[1]/section[1]/div[3]/div[4]/div[1]")
	public WebElement TotProdPriceAttributeVal;
	
	@FindBy(how = How.XPATH, using = "//body/div[@id='tealiumCustomEvent']/div[1]/section[1]/main[1]/div[1]/ul[1]/li[1]/div[2]/div[1]/div[2]/a[1]")
	public WebElement ReturnItemsLink;
	
	@FindBy(how = How.XPATH, using = "//h2[contains(text(),'Items')]")
	public WebElement OrderDetailPageItems;
	
	@FindBy(how = How.XPATH, using = "//ul[@class='p3-page-order-history__orders']//li[1]")
	public WebElement OrderDetailPageTitle;

	@FindBy(how = How.XPATH, using = "//div[@class='p3-page-order-details__est_ship'][1]")
	public WebElement EstShiptodate;

	
	public OrderHistoryDetailsPage(WebDriver driver) {
		// TODO Auto-generated constructor stub

		this.driver = driver;
		new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(this.driver, this);
	}
}
