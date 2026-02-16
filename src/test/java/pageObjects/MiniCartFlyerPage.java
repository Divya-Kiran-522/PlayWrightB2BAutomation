package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class MiniCartFlyerPage extends BaseClass {

	public Locator registerYourProductLink;
	public Locator countryDropdownLink;
	public Locator currentCountry;
	public Locator MiniCartFlyerIcon;
	public Locator MiniCartFlyerCheckout;

	public MiniCartFlyerPage() {
		registerYourProductLink = page.locator("xpath=//a[text()='Register Your Product']");
		countryDropdownLink = page.locator("#country-dropdown-link");
		currentCountry = page.locator(".current-lang");
		MiniCartFlyerIcon = page.locator("xpath=//img[contains(@alt,'Cart')]//parent::button");
		MiniCartFlyerCheckout = page.locator("xpath=//a[contains(text(),'Checkout')]");
	}
}
