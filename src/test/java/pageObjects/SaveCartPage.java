package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class SaveCartPage extends BaseClass {

	public Locator SavedCartFirstCard;
	public Locator SavedCartPageTitle;
	public Locator SortByLabel;
	public Locator SavedCartsDD;
	public Locator ByDateSaved;
	public Locator ByNameDDVal;
	public Locator ByTotalDDVal;
	public Locator SavedCartToggleButton1;
	public Locator RestoreButton1;
	public Locator DeleteButton1;
	public Locator ModifiedDate1;
	public Locator QTY1;
	public Locator SavedCartPrice1;
	public Locator SavedCartDesc;
	public Locator RestoreCartHeading;
	public Locator RestoreCartMsg;
	public Locator CheckBoxText;
	public Locator RestoreCartCheckBox;
	public Locator RestoreCartCancelButton;
	public Locator RestoreCartRestoreButton;

	public SaveCartPage() {
		SavedCartFirstCard = page.locator("xpath=(//ul[@class='p3-page-saved-carts__list']//li[@class='p3-page-saved-carts__item'])[1]");
		SavedCartPageTitle = page.locator("xpath=//span[text()='Saved Carts']");
		SortByLabel = page.locator("xpath=//p[contains(text(),'Sort by')]");
		SavedCartsDD = page.locator("xpath=//div[contains(@data-dropdown,'p3-dropdown__sort-by')]//div[@class='p3-dropdown__button']");
		ByDateSaved = page.locator("xpath=//input[contains(@value,'byDateSaved')]//parent::label");
		ByNameDDVal = page.locator("xpath=//input[contains(@value,'Name')]//parent::label");
		ByTotalDDVal = page.locator("xpath=//input[contains(@value,'Total')]//parent::label");
		SavedCartToggleButton1 = page.locator("xpath=(//div[@class='p3-popup-menu'])[1]//button");
		RestoreButton1 = page.locator("xpath=(//button[contains(text(),'Restore')])[1]");
		DeleteButton1 = page.locator("xpath=(//button[contains(text(),'Delete')])[1]");
		ModifiedDate1 = page.locator("xpath=(//p[contains(text(),'Modified')])[1]");
		QTY1 = page.locator("xpath=//body/div[2]/div[4]/div[1]/div[1]/div[1]/div[1]/section[1]/main[1]/div[2]/form[1]/ul[1]/li[1]/div[1]/div[1]/div[2]/div[2]/span[1]");
		SavedCartPrice1 = page.locator("xpath=(//div[@class='p3-page-saved-carts__cart-qty-and-price'])[1]//span[@class='p3-page-saved-carts__cart-price']");
		SavedCartDesc = page.locator("xpath=(//p[@class='p3-page-saved-carts__cart-description'])[1]");
		RestoreCartHeading = page.locator("xpath=//h4[contains(text(),'Restore Cart')]");
		RestoreCartMsg = page.locator("xpath=//p[contains(text(),'The following saved cart will restore as active cart:')]");
		CheckBoxText = page.locator("xpath=//span[contains(text(),'Keep a copy of this cart on saved list')]");
		RestoreCartCheckBox = page.locator("xpath=//input[@name='keepRestoredCart']//parent::label");
		RestoreCartCancelButton = page.locator("xpath=//button[contains(text(),'CANCEL')]");
		RestoreCartRestoreButton = page.locator("xpath=//button[contains(text(),'RESTORE')]");
	}
}
