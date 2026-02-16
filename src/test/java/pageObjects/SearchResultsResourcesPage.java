package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class SearchResultsResourcesPage extends BaseClass {

	public Locator registerYourProductLink;
	public Locator countryDropdownLink;
	public Locator currentCountry;
	public Locator pageBody;

	public SearchResultsResourcesPage() {
		registerYourProductLink = page.locator("xpath=//a[text()='Register Your Product']");
		countryDropdownLink = page.locator("#country-dropdown-link");
		currentCountry = page.locator(".current-lang");
		pageBody = page.locator("xpath=//body");
	}
}
