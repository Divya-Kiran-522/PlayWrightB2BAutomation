package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class BackOfficePage extends BaseClass {

	public Locator UsernameLabel;
	public Locator UsernameTextFeild;
	public Locator PasswordLabel;
	public Locator PasswordTextFeild;
	public Locator LoginButton;
	public Locator Propertiestab;
	public Locator Adminproperty;
	public Locator SAPAdvanceSearchCTA;
	public Locator Advancesearchvaluecontains;
	public Locator BackofficeSearch;
	public Locator BackofficeSearchCTA;
	public Locator Estconfig;
	public Locator EstValue;
	public Locator SAPLogout;

	public BackOfficePage() {
		UsernameLabel = page.locator("xpath=//span[contains(text(),'Username:')]");
		UsernameTextFeild = page.locator("xpath=//input[@name= 'j_username']");
		PasswordLabel = page.locator("xpath=//span[contains(text(),'Password:')]");
		PasswordTextFeild = page.locator("xpath=//input[@name='j_password']");
		LoginButton = page.locator("xpath=//button[@class='login_btn y-btn-primary z-button']");
		Propertiestab = page.locator("xpath=//span[contains(text(),'Properties')]");
		Adminproperty = page.locator("xpath=//span[contains(text(),'Admin Property')]");
		SAPAdvanceSearchCTA = page.locator("xpath=//button[@class='yw-toggle-advanced-search z-button']");
		Advancesearchvaluecontains = page.locator("xpath=/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[3]/table[1]/tbody[1]/tr[1]/td[2]/div[1]/span[1]/input[1]");
		BackofficeSearch = page.locator("xpath=/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[3]/table[1]/tbody[1]/tr[1]/td[3]/div[1]/input[1]");
		BackofficeSearchCTA = page.locator("xpath=//button[@class='yw-textsearch-searchbutton y-btn-primary z-button']");
		Estconfig = page.locator("xpath=//span[contains(text(),'com.cgi.est.ship.date.enabled')]");
		EstValue = page.locator("xpath=//input[@value='true']");
		SAPLogout = page.locator("xpath=/html/body/div[1]/div/div/div[2]/div[2]/div[1]/div[1]/div/div[2]/div/div[3]/a/span/img");
	}
}
