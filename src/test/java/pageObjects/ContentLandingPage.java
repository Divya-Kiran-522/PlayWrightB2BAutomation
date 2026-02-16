package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class ContentLandingPage extends BaseClass {

	public Locator CoOpLabel;
	public Locator CoOpLink;
	public Locator ShopNowLink;
	public Locator PartnerRewardsLink;
	public Locator LiftMasterLogo;
	public Locator Captcha;

	public ContentLandingPage() {
		CoOpLabel = page.locator("xpath=//h1[contains(text(),'Looking to advertise in your local market? You came to the right place')]");
		CoOpLink = page.locator("xpath=(//a[contains(text(),'Visit the Co-Op Portal')])[1]");
		ShopNowLink = page.locator("xpath=//a[contains(text(),'Shop Now')]");
		PartnerRewardsLink = page.locator("xpath=//a[contains(text(),'LiftMaster Partner Rewards')]");
		LiftMasterLogo = page.locator("xpath=//a[contains(@class,'forceCommunityThemeLogo')]");
		Captcha = page.locator("xpath=//div[contains(@id,'g-recaptcha_widget')]");
	}
}
