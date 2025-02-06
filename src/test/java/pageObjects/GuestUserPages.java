package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseClass.BaseClass;

public class GuestUserPages extends BaseClass{
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(how = How.XPATH, using = "(//a[contains(text(),'Become a Partner')])[1]")
	public WebElement BecomeApartnerLinkPLP;
	
	@FindBy(how = How.XPATH, using = "//a[@class='p3-link p3-link-external']")
	public WebElement BecomeApartnerPDP;
	
	@FindBy(how = How.XPATH, using = "//a[contains(text(),'Become a Partner')]")
	public WebElement BecomeApartnerPDPsticky;
	
	public GuestUserPages(WebDriver driver) {
		this.driver = driver;
		new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(this.driver, this);
	}
}
