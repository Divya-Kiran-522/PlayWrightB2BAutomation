package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class SavedCartDetailsPage extends BaseClass {

	public Locator SavedCartFirstCard;
	public Locator SavedCartName;
	public Locator SavedCartDescriptionLabel;
	public Locator SavedCartDeleteCTA;
	public Locator SavedCartEditCTA;
	public Locator SavedCartRestoreCTA;
	public Locator SavedCartDisclaimerText;
	public Locator SavedCartProductName;
	public Locator SavedCartProductDesc;
	public Locator SavedCartProductPrice;

	public SavedCartDetailsPage() {
		SavedCartFirstCard = page.locator("xpath=(//a[@class='p3-page-saved-carts__cart-name'])[1]");
		SavedCartName = page.locator("xpath=//h1[@class='p3-page-saved-cart-details__page-title']");
		SavedCartDescriptionLabel = page.locator("xpath=//span[@class='p3-page-saved-cart-details__description-label']");
		SavedCartDeleteCTA = page.locator("xpath=//button[@class='p3-button__outlined']");
		SavedCartEditCTA = page.locator("xpath=//button[@class='p3-button__outlined edit-saved-cart']");
		SavedCartRestoreCTA = page.locator("xpath=//button[@class='p3-button__outlined edit-saved-cart']");
		SavedCartDisclaimerText = page.locator("xpath=//p[@class='p3-page-saved-cart-details__disclaimer']");
		SavedCartProductName = page.locator("xpath=//a[@class='p3-product__name']");
		SavedCartProductDesc = page.locator("xpath=//p[@class='p3-product__description']");
		SavedCartProductPrice = page.locator("xpath=//p[@class='p3-product__total-price']");
	}
}
