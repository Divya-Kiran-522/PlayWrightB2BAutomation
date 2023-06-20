package pageObjects;

import baseClass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BackOfficePage extends BaseClass {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Username:')]")
    public WebElement UsernameLabel;

    @FindBy(how = How.XPATH, using = "//input[@name= 'j_username']")
    public WebElement UsernameTextFeild;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Password:')]")
    public WebElement PasswordLabel;

    @FindBy(how = How.XPATH, using = "//input[@name='j_password']")
    public WebElement PasswordTextFeild;

    @FindBy(how = How.XPATH, using = "//button[@class='login_btn y-btn-primary z-button']")
    public WebElement LoginButton;
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Properties')]")
    public WebElement Propertiestab;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Admin Property')]")
    public WebElement Adminproperty;

    @FindBy(how = How.XPATH, using = "//button[@class='yw-toggle-advanced-search z-button']")
    public WebElement SAPAdvanceSearchCTA;

    @FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[3]/table[1]/tbody[1]/tr[1]/td[2]/div[1]/span[1]/input[1]")
    public WebElement Advancesearchvaluecontains;

    @FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[3]/table[1]/tbody[1]/tr[1]/td[3]/div[1]/input[1]")
    public WebElement BackofficeSearch;

    @FindBy(how = How.XPATH, using = "//button[@class='yw-textsearch-searchbutton y-btn-primary z-button']")
    public WebElement BackofficeSearchCTA;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'com.cgi.est.ship.date.enabled')]")
    public WebElement Estconfig;

    @FindBy(how = How.XPATH, using = "//input[@value='true']")
    public WebElement EstValue;

    @FindBy(how = How.XPATH, using = "/html/body/div[1]/div/div/div[2]/div[2]/div[1]/div[1]/div/div[2]/div/div[3]/a/span/img")
    public WebElement SAPLogout;










    public BackOfficePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(this.driver, this);
    }
}
