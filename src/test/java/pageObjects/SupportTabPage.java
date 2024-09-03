package pageObjects;

import baseClass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SupportTabPage extends BaseClass {

    WebDriver driver;
    WebDriverWait wait;


    @FindBy(how = How.ID, using = "mainNavIpxSupportTopItem")
    public WebElement supporttab;

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Contact Us')]")
    public WebElement verifySupportTab;


    //WebElement shadowRoot = (WebElement) jsDriver.executeScript("return arguments[0].shadowRoot", shadowHost);
    //WebElement shadowContent = shadowRoot.findElement(By.cssSelector("#shadow_content"));

    //@FindBy(how = How., using = "document.querySelector(\"#coveo-ipx-c0a413e5-f2b4-48d9-a9d8-863779c5d5cf\").shadowRoot.querySelector(\"#atomic-ipx-embedded-4lhhn > div:nth-child(1) > atomic-layout-section > atomic-search-box\").shadowRoot.querySelector(\"div > atomic-focus-detector > div > input\")")
    //public WebElement Search;

    @FindBy(how = How.XPATH, using = "//button[contains(@class,'btn-primary flex items-center justify-center w-12 h-auto rounded-r-md rounded-l-none -my-px -mr-px shrink-0 ripple-parent ripple-relative')]")
    public WebElement SearchButton;

    @FindBy(how = How.XPATH, using = "//a[contains(text(), 'All')]")
    public WebElement SupportFirstSubTab;

    @FindBy(how = How.XPATH, using = "//a[contains(text(), 'Articles')]")
    public WebElement SupportSecondSubTab;

    @FindBy(how = How.XPATH, using = "//a[contains(text(), 'Videos')]")
    public WebElement SupportThirdSubTab;

    @FindBy(how = How.XPATH, using = "//a[contains(text(), 'Manuals')]")
    public WebElement SupportFourthSubTab;

    @FindBy(how = How.XPATH, using = "//a[contains(text(), 'Parts')]")
    public WebElement SupportFifthSubTab;






}
