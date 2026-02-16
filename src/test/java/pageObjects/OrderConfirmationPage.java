package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class OrderConfirmationPage extends BaseClass {

	public Locator OrderStatusLink;
	public Locator OrderConfMessageText;
	public Locator frOrderConfMessageText;
	public Locator Orderconfirmationpageheader;
	public Locator EstShipdate;

	public OrderConfirmationPage() {
		OrderStatusLink = page.locator("xpath=//a[contains(text(),'Order Status')]");
		OrderConfMessageText = page.locator("#globalMessages > section > div > div.p3-toast__message-wrapper > div");
		frOrderConfMessageText = page.locator("xpath=//p[contains(text(),'Merci! Order')]");
		Orderconfirmationpageheader = page.locator("xpath=//h2[contains(text(),'Shipping & Delivery')]");
		EstShipdate = page.locator("xpath=//p[@class = 'p3-product__estshipdate']");
	}
}
