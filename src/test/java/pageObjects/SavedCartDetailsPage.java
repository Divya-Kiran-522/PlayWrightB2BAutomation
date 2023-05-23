package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import baseClass.BaseClass;

public class SavedCartDetailsPage extends BaseClass {

    WebDriver driver;
    WebDriverWait wait;


    @FindBy(how = How.XPATH, using = "(//a[@class='p3-page-saved-carts__cart-name'])[1]")
    public WebElement SavedCartFirstCard;

    @FindBy(how = How.XPATH, using = "//h1[@class='p3-page-saved-cart-details__page-title']")
    public WebElement SavedCartName;

    @FindBy(how = How.XPATH, using = "//span[@class='p3-page-saved-cart-details__description-label']")
    public WebElement SavedCartDescriptionLabel;

    @FindBy(how = How.XPATH, using = "//button[@class='p3-button__outlined']")
    public WebElement SavedCartDeleteCTA;

    @FindBy(how = How.XPATH, using = "//button[@class='p3-button__outlined edit-saved-cart']")
    public WebElement SavedCartEditCTA;

    @FindBy(how = How.XPATH, using = "//button[@class='p3-button__outlined edit-saved-cart']")
    public WebElement SavedCartRestoreCTA;

    @FindBy(how = How.XPATH, using = "//p[@class='p3-page-saved-cart-details__disclaimer']")
    public WebElement SavedCartDisclaimerText;

    @FindBy(how = How.XPATH, using = "//a[@class='p3-product__name']")
    public WebElement SavedCartProductName;

    @FindBy(how = How.XPATH, using = "//p[@class='p3-product__description']")
    public WebElement SavedCartProductDesc;

    @FindBy(how = How.XPATH, using = "//p[@class='p3-product__total-price']")
    public WebElement SavedCartProductPrice;





    public SavedCartDetailsPage(WebDriver driver) {
        this.driver = driver;
        new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(this.driver, this);
    }
}
