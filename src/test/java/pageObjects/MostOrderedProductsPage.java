package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class MostOrderedProductsPage extends BaseClass {

	public Locator MostOrderedProductsPriceDisc;
	public Locator MostOrderedProductsTab;
	public Locator MostOrderedProductsImage;
	public Locator MostOrderedProductsName;
	public Locator MostOrderedProductSummary;
	public Locator MostOrderedProductPrice;
	public Locator MostOrderedProductQTYBox;
	public Locator MostOrderedProductCTA;

	public MostOrderedProductsPage() {
		MostOrderedProductsPriceDisc = page.locator("xpath=//div[contains(@class,'p3-plp__heading')]//span[contains(text(),'All prices shown are')]//parent::li");
		MostOrderedProductsTab = page.locator("xpath=//div[@class='p3-plp__heading']//li[contains(text(),'Products')]");
		MostOrderedProductsImage = page.locator("xpath=(//div[@class='p3-plp__tabs']//li[@class='p3-plp__product-item'])[1]//img");
		MostOrderedProductsName = page.locator("xpath=(//div[@class='p3-plp__tabs']//li[@class='p3-plp__product-item'])[1]//h2");
		MostOrderedProductSummary = page.locator("xpath=(//div[@class='p3-plp__tabs']//li[@class='p3-plp__product-item'])[1]//div[@class='p3-plp__product-description']");
		MostOrderedProductPrice = page.locator("xpath=(//div[@class='p3-plp__tabs']//li[@class='p3-plp__product-item'])[1]//span");
		MostOrderedProductQTYBox = page.locator("xpath=(//div[@class='p3-plp__tabs']//li[@class='p3-plp__product-item'])[1]//input");
		MostOrderedProductCTA = page.locator("xpath=(//div[@class='p3-plp__tabs']//li[@class='p3-plp__product-item'])[1]//button");
	}
}
