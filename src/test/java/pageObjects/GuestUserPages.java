package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class GuestUserPages extends BaseClass {

	public Locator BecomeApartnerLinkPLP;
	public Locator BecomeApartnerPDP;
	public Locator BecomeApartnerPDPsticky;

	public GuestUserPages() {
		BecomeApartnerLinkPLP = page.locator("xpath=(//a[contains(text(),'Become a Partner')])[1]");
		BecomeApartnerPDP = page.locator("xpath=//a[@class='p3-link p3-link-external']");
		BecomeApartnerPDPsticky = page.locator("xpath=//a[contains(text(),'Become a Partner')]");
	}
}
