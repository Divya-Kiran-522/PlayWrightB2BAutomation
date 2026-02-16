package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class SupportTabPage extends BaseClass {

	public Locator supporttab;
	public Locator verifySupportTab;
	public Locator SearchButton;
	public Locator SupportFirstSubTab;
	public Locator SupportSecondSubTab;
	public Locator SupportThirdSubTab;
	public Locator SupportFourthSubTab;
	public Locator SupportFifthSubTab;

	public SupportTabPage() {
		supporttab = page.locator("#mainNavIpxSupportTopItem");
		verifySupportTab = page.locator("xpath=//a[contains(text(),'Contact Us')]");
		SearchButton = page.locator("xpath=//button[contains(@class,'btn-primary flex items-center justify-center w-12 h-auto rounded-r-md rounded-l-none -my-px -mr-px shrink-0 ripple-parent ripple-relative')]");
		SupportFirstSubTab = page.locator("xpath=//a[contains(text(), 'All')]");
		SupportSecondSubTab = page.locator("xpath=//a[contains(text(), 'Articles')]");
		SupportThirdSubTab = page.locator("xpath=//a[contains(text(), 'Videos')]");
		SupportFourthSubTab = page.locator("xpath=//a[contains(text(), 'Manuals')]");
		SupportFifthSubTab = page.locator("xpath=//a[contains(text(), 'Parts')]");
	}
}
