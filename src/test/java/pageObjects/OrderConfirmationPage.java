package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseClass.BaseClass;

public class OrderConfirmationPage extends BaseClass{
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(how = How.XPATH, using = "//a[contains(text(),'Order Status')]")
	public WebElement OrderStatusLink;
	
	@FindBy(how = How.CSS, using = "#globalMessages > section > div > div.p3-toast__message-wrapper > div")
	public WebElement OrderConfMessageText;
	
	@FindBy(how = How.XPATH, using = "//p[contains(text(),'Merci! Order')]")
	public WebElement frOrderConfMessageText;

	@FindBy(how = How.XPATH, using = "//h2[contains(text(),'Shipping & Delivery')]")
	public WebElement Orderconfirmationpageheader;


	@FindBy(how = How.XPATH, using = "//p[@class = 'p3-product__estshipdate']")
	public WebElement EstShipdate;

	
	public OrderConfirmationPage(WebDriver driver) {
		this.driver = driver;
		new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(this.driver, this);
	}
}
