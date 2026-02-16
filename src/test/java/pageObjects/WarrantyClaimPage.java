package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class WarrantyClaimPage extends BaseClass {

	public Locator WarrantyClaimHomeOwner;
	public Locator WarrantyClaimTitle;
	public Locator WarrantyClaimServiceCallInfo;
	public Locator WarrantyClaimCheckMark;
	public Locator WarrantyClaimCheckNextButton;
	public Locator WsupportProgramTCPage;
	public Locator WContactTextTCPage;
	public Locator WContactLinkTCPage;
	public Locator ToastMessage;
	public Locator WCServiceDate;
	public Locator ContactPersonTB;
	public Locator ContactPersonLabel;
	public Locator WarrantyProductYesorNo;
	public Locator WarrantyClaimYesButton;
	public Locator WarrantyClaimNoButton;
	public Locator CDORadioButton;
	public Locator ResidentialRadioButton;
	public Locator ProductDidYouService;
	public Locator CountryDD;
	public Locator CountryDDCA;
	public Locator CountryDDUSA;
	public Locator Address1;
	public Locator Address2;
	public Locator CityName;
	public Locator StateDD;
	public Locator StateDDAZ;
	public Locator PostCode;
	public Locator OpenerModelNum;
	public Locator OpenerSerialNum;
	public Locator OriginalInstalDate;
	public Locator ProblemTextBox;
	public Locator RemedyTextArea;
	public Locator PartsReplacedTB;
	public Locator warrantyClaimSaveButton;
	public Locator ToastMsgWarrantyClaim;

	public WarrantyClaimPage() {
		WarrantyClaimHomeOwner = page.locator("xpath=//h2[text()='Homeowner']");
		WarrantyClaimTitle = page.locator("xpath=//form[@id='warrantyClaimForm']//h1[contains(text(),'Warranty Support Claim Processing')]");
		WarrantyClaimServiceCallInfo = page.locator("xpath=//h2[text()='Service Call Info']");
		WarrantyClaimCheckMark = page.locator("xpath=//span[contains(@class,'p3-checkbox__checkmark')]");
		WarrantyClaimCheckNextButton = page.locator("#agreeToTermsNext");
		WsupportProgramTCPage = page.locator("xpath=//p[contains(text(),'Warranty Support Program')]");
		WContactTextTCPage = page.locator("xpath=//p[contains(text(),'If you have any questions about the warranty support claim process, please contact Customer Care at (800) 323-2276, or')]");
		WContactLinkTCPage = page.locator("xpath=//a[contains(text(),'customer.service@chamberlain.com')]");
		ToastMessage = page.locator("xpath=//div[contains(text(),'Your Warranty Support Claim has been submitted')]");
		WCServiceDate = page.locator("[name='serviceDate']");
		ContactPersonTB = page.locator("[name='contactPerson']");
		ContactPersonLabel = page.locator("xpath=//span[contains(text(),'Contact Person *')]");
		WarrantyProductYesorNo = page.locator("xpath=//p[contains(text(),'Is the product in warranty? *')]");
		WarrantyClaimYesButton = page.locator("xpath=//input[@value='true' and @name='inWarranty']//following-sibling::span");
		WarrantyClaimNoButton = page.locator("xpath=//input[@value='false' and @name='inWarranty']//following-sibling::span");
		CDORadioButton = page.locator("xpath=//input[@value='false' and @name='isResidentialOpener']//following-sibling::span");
		ResidentialRadioButton = page.locator("xpath=//input[@value='true' and @name='isResidentialOpener']//following-sibling::span");
		ProductDidYouService = page.locator("xpath=//p[contains(text(),'Which product did you service? *')]");
		CountryDD = page.locator("xpath=//div[@data-dropdown='p3-dropdown__deliveryAddressForm_country']//div[@class='p3-dropdown__button']");
		CountryDDCA = page.locator("xpath=//input[@id='p3-dropdown__deliveryAddressForm_country-0']//parent::label");
		CountryDDUSA = page.locator("xpath=//input[@id='p3-dropdown__deliveryAddressForm_country-1']//parent::label");
		Address1 = page.locator("[name='line1']");
		Address2 = page.locator("[name='line2']");
		CityName = page.locator("[name='townCity']");
		StateDD = page.locator("xpath=//div[@data-dropdown='p3-dropdown__deliveryAddressForm_region']//div[@class='p3-dropdown__button']");
		StateDDAZ = page.locator("xpath=//input[@value='US-AZ']//parent::label");
		PostCode = page.locator("[name='postcode']");
		OpenerModelNum = page.locator("[name='modelNumber']");
		OpenerSerialNum = page.locator("[name='serialNumber']");
		OriginalInstalDate = page.locator("[name='originalInstallationDate']");
		ProblemTextBox = page.locator("[name='problem']");
		RemedyTextArea = page.locator("[name='remedy']");
		PartsReplacedTB = page.locator("[name='partsReplaced']");
		warrantyClaimSaveButton = page.locator("#warrantyClaimFormSave");
		ToastMsgWarrantyClaim = page.locator("xpath=//p[contains(text(),'Your Warranty Support Claim has been submitted')]");
	}
}
