package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class QuickOrderPage extends BaseClass {

	public Locator registerYourProductLink;
	public Locator QuickOrderTextBox;
	public Locator QuickOrderAddToCart;
	public Locator currentCountry;
	public Locator QuickOrderPopUP;
	public Locator QuickOrderPopUP1;
	public Locator QuickOrderPopUP2;
	public Locator QuickOrderWidgetTitle;
	public Locator QuickOrdercloseicon;
	public Locator QuickOrderTextBoxTitle;
	public Locator QuickOrderQTYBoxTitle;
	public Locator QuickOrderQTYBox;
	public Locator QuickOrderSuccessMessage;
	public Locator QuickOrderErrorMessage;
	public Locator QuickOrderErrorMessageSpecialCharacters;

	public QuickOrderPage() {
		registerYourProductLink = page.locator("xpath=//a[text()='Register Your Product']");
		QuickOrderTextBox = page.locator("#quickOrderSearch");
		QuickOrderAddToCart = page.locator("#quickOrderButton");
		currentCountry = page.locator(".current-lang");
		QuickOrderPopUP = page.locator("xpath=//button[@data-tealium-eyebrow-label= 'Quick Order']");
		QuickOrderPopUP1 = page.locator("xpath=//ul[@class='p3-header__navigation-secondary']//button[@data-tealium-eyebrow-label= 'Quick Order']");
		QuickOrderPopUP2 = page.locator("xpath=//button[normalize-space()='Quick Order']");
		QuickOrderWidgetTitle = page.locator("xpath=//h2[contains(text(),'QUICK ORDER')]");
		QuickOrdercloseicon = page.locator("xpath=//h2[contains(text(),'QUICK ORDER')]/following-sibling::button");
		QuickOrderTextBoxTitle = page.locator("xpath=//span[contains(text(),'Part, Accessory or Model Number')]");
		QuickOrderQTYBoxTitle = page.locator("xpath=//span[contains(text(),'QTY')]");
		QuickOrderQTYBox = page.locator("#quickOrderQty");
		QuickOrderSuccessMessage = page.locator("xpath=//p[contains(text(),'has been added to your cart')]");
		QuickOrderErrorMessage = page.locator("xpath=//p[contains(text(),'No exact match found; please try the search bar.')]");
		QuickOrderErrorMessageSpecialCharacters = page.locator("xpath=//p[contains(text(),'LiftMaster product numbers should not have special characters other than dashes or underscores. Please check your entry and try again.')]");
	}
}
