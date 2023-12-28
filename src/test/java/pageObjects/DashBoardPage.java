package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseClass.BaseClass;

public class DashBoardPage extends BaseClass{
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(how = How.XPATH, using = "//body/div[@id='colorbox']/div[@id='cboxWrapper']/div[2]/div[2]/div[1]/div[1]/div[1]/button[1]")
	public WebElement DashboardClosepopup;
	
	public DashBoardPage(WebDriver driver) {
		// TODO Auto-generated constructor stub

		this.driver = driver;
		new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(this.driver, this);
	}
}
