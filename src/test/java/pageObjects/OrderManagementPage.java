package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseClass.BaseClass;

public class OrderManagementPage extends BaseClass{
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(how = How.XPATH, using = "//h1[text()='Order Management']")
	public WebElement OrderManagementTitle;
	
	@FindBy(how = How.XPATH, using = "//a[text()='Saved Carts']")
	public WebElement OrderManagementSavedCartLink;
	


	@FindBy(how = How.XPATH, using = "//*[@id=\"headerNavSection\"]/div/div[2]/ul/li[1]/ul/div/div[3]/div/li[6]/a")
	public WebElement OrderManagementSubmitClaimLink1;

	@FindBy(how = How.XPATH, using = "//div[@class='col-md-6 col-xs-12 border marright']//a[normalize-space()='Order History']")
	public WebElement OrderManagementOrderHistoryLink;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"p3-content-section\"]/div/div[2]/div/div/div[2]/div[2]/div/div[2]/a")
	public WebElement OrderManagementRGASubmissionPageLink;
	
	@FindBy(how = How.XPATH, using = "//p[contains(text(),'Please contact Customer Care at (800) 323-2276 for any orders older than 120 days.')]")
	public WebElement OrderHistoryCustomerDesc;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"p3-content-section\"]/div/div[2]/div/div/div[2]/div[2]/p")
	public WebElement ReturnHistoryCustCareDesc;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"p3-content-section\"]/div/div[2]/div/div/div[2]/div[2]/div/div[1]/p/a")
	public WebElement ReturnHistoryLink;

	@FindBy(how = How.XPATH, using = "//*[@id=\"headerNavSection\"]/div/div[2]/ul/li[1]/ul/div/div[3]/div/li[4]/a")
	public WebElement ReturnHistoryLink1;

	
	@FindBy(how = How.XPATH, using = "//*[@id=\"p3-content-section\"]/div/div[2]/div/div/div[2]/div[2]/div/div[2]/a")
	public WebElement ReturnItemsLink;
	
	@FindBy(how = How.XPATH, using = "//p[contains(text(),'Warranty Claims')]")
	public WebElement WarrantyClaimsHeaderText;
	
	@FindBy(how = How.XPATH, using = "//a[contains(text(),'Submit claim')]")
	public WebElement WarrantyClaimLink;

	@FindBy(how = How.XPATH, using = "//a[text()='Submit claim']")
	public WebElement OrderManagementSubmitClaimLink;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"p3-content-section\"]/div/div[2]/div/div/div[3]/div[2]/p[1]/a")
	public WebElement SavedCartLink;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"p3-content-section\"]/div/div[2]/div/div/div[3]/div[2]/p[2]")
	public WebElement SavedCartDesc;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"p3-content-section\"]/div/div[2]/div/div/div[3]/div[1]/p[1]/a")
	public WebElement MyTemplatesLink;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"p3-content-section\"]/div/div[2]/div/div/div[3]/div[1]/p[2]")
	public WebElement MyTemplatesDesc;
	
	public OrderManagementPage(WebDriver driver) {

		this.driver = driver;
		new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(this.driver, this);
	}
}
