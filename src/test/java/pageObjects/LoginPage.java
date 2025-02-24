package pageObjects;

import baseClass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BaseClass{
	
	WebDriver driver;
	WebDriverWait wait;



	@FindBy(how = How.XPATH, using = "//div[@id='loginForm1']")
	public WebElement loginform;
	
	@FindBy(how = How.XPATH, using = "//input[@id='signInName']")
	public WebElement userName;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"onetrust-accept-btn-handler\"]")
	public WebElement acceptBrowser;
	
	@FindBy(how = How.XPATH, using = "//input[@id='password']")
	public WebElement password;
	
	@FindBy(how = How.XPATH, using = "//button[@id='next']")
	public WebElement signinButton;
	
	@FindBy(how = How.XPATH, using = "//h2[contains(text(),'Sign Into Your Partner Account')]")
	public WebElement PartnerAccountSignInHeader;
	
	@FindBy(how = How.XPATH, using = "//h4[contains(text(),'Connexion au compte partenaire')]")
	public WebElement PartnerAccountSignInHeaderfr;
	
	@FindBy(how = How.XPATH, using = "//h4[contains(text(),'Inicio de sesión de cuenta de socio')]")
	public WebElement PartnerAccountSignInHeaderesp;

	@FindBy(how = How.XPATH, using = "//div[@id='GLGOLanguageSelector']")
	public WebElement LanguageSelector;
	
	@FindBy(how = How.XPATH, using = "//input[@id='lang-selection-text-en']//parent::label")
	public WebElement EnglishLang;
	
	@FindBy(how = How.XPATH, using = "//input[@id='lang-selection-text-fr']//parent::label")
	public WebElement FrenchLang;
	
	@FindBy(how = How.XPATH, using = "//input[@id='lang-selection-text-es']//parent::label")
	public WebElement SpanishLang;
	
	@FindBy(how = How.XPATH, using = "//div[@class = 'rememberme-frame']")
	public WebElement RememberMeCheckBox;
	
	@FindBy(how = How.ID, using = "forgotPassword")
	public WebElement ForgotPasswordButton;


	@FindBy(how = How.XPATH, using = "//div[@id='cboxLoadedContent']")
	public WebElement ForgotPasswordDialougebox;


	@FindBy(how = How.XPATH, using = "//div[@id='dialog-body__forgot-password']")
	public WebElement ForgotPasswordPopUp;

	@FindBy(how = How.XPATH, using = "//form[@id='forgottenPwdForm']")
	public WebElement ForgotPasswordPopUp1;

	//div[@id='dialog-body__forgot-password']

	@FindBy(how = How.XPATH, using = "//h4[normalize-space()='Forgot password?']")
	public WebElement ForgotPwdPopupHeader;
	
	@FindBy(how = How.XPATH, using = "//span[@class='p3-dialog__label form-required-label']")
	public WebElement ForgotPwdPopupReqLabel;
	
	@FindBy(how = How.XPATH, using = "//p[@class='p3-dialog__message']")
	public WebElement ForgotPwdPopupText;
	
	@FindBy(how = How.XPATH, using = "//div[@id='dialog-body__forgot-password']//form[@id='forgottenPwdForm']//input[@id='forgottenPwdEmail']")
	public WebElement EmailAdd;

	@FindBy(how = How.XPATH, using = "//label[@for='forgottenPwdEmail']")
	public WebElement EmailLabel;

	//label[@for='forgottenPwdEmail']
	
	@FindBy(how = How.XPATH, using = "//button[@id='forgottenPwdFormSave']")
	public WebElement ForgotPwdSendEmailBtn;
	
	@FindBy(how = How.XPATH, using = "//button[@id='forgottenPwdFormClose']")
	public WebElement ForgotPwdCancelBtn;
	
	@FindBy(how = How.XPATH, using = "//div[@class='p3-authentication__signup-inputs-title']")
	public WebElement SignUpLabel;
	
	@FindBy(how = How.XPATH, using = "//div[@class='p3-authentication__signup-inputs-acc-number-submit']")
	public WebElement StartSignUpBtn;

	@FindBy(how = How.XPATH, using = "//div[@class='p3-authentication__signup-inputs-acc-number-submit active']")
	public WebElement StartSignUpActiveBtn;


	@FindBy(how = How.XPATH, using = "//input[@id='secureportal.customerNumber']")
	public WebElement LMAccountNumberFeild;

	@FindBy(how = How.XPATH, using = "//a[normalize-space()='I want to become an authorized LiftMaster partner']")
	public WebElement AuthorizedLMPartnerBtn;

	@FindBy(how = How.XPATH, using = "//a[contains(text(),'I am only interested in ordering parts and accesso')]")
	public WebElement IamonlyinterestedBtn;

	@FindBy(how = How.XPATH, using = "//h4[contains(text(),'Partner Account Sign up')]")
	public WebElement RegisterSplashPageHeading;
	
	@FindBy(how = How.XPATH, using = "//h2[contains(text(),'Does your company already have a LiftMaster partner account')]")
	public WebElement RegisterSplashPageLabel;
	
	@FindBy(how = How.XPATH, using = "//strong[contains(text(),'I know')]")
	public WebElement IKnowbtn;
	
	@FindBy(how = How.XPATH, using = "//strong[contains(text(),'I don')]")
	public WebElement IdontKnowbtn;
	
	@FindBy(how = How.XPATH, using = "//li[@class = 'p3-registration-splash__item']//a[strong = 'Create Guest Account']")
	public WebElement GuestRegBtn;
	
	@FindBy(how = How.XPATH, using = "//h4[contains(text(),'Partner Account Sign up')]")
	public WebElement RegisterPageHeader;
	
	@FindBy(how = How.NAME, using = "accountNumber")
	public WebElement AccountNumberTB;
	
	@FindBy(how = How.NAME, using = "companyAddressPostalCode")
	public WebElement PostalCodeTB;
	
	@FindBy(how = How.NAME, using = "name")
	public WebElement FNameandLName;
	
	@FindBy(how = How.XPATH, using = "//div[@data-dropdown='p3-dropdown__registrationForm_position']//div[@class='p3-dropdown__button']")
	public WebElement PositionDD;
	
	@FindBy(how = How.XPATH, using = "//input[@value='b2bposition_owner']//parent::label")
	public WebElement PositionDDOwnerVal;
	
	@FindBy(how = How.XPATH, using = "//input[@value='b2bposition_purchasing']//parent::label")
	public WebElement PositionDDPurchasingVal;
	
	@FindBy(how = How.XPATH, using = "//input[@value='b2bposition_sales']//parent::label")
	public WebElement PositionDDSalesVal;
	
	@FindBy(how = How.XPATH, using = "//input[@value='b2bposition_branch']//parent::label")
	public WebElement PositionDDBranchVal;
	
	@FindBy(how = How.XPATH, using = "//input[@value='b2bposition_marketing']//parent::label")
	public WebElement PositionDDMarketingVal;
	
	@FindBy(how = How.XPATH, using = "//input[@value='b2bposition_service']//parent::label")
	public WebElement PositionDDServiceVal;
	
	@FindBy(how = How.XPATH, using = "//input[@value='b2bposition_tech']//parent::label")
	public WebElement PositionDDTechVal;
	
	@FindBy(how = How.XPATH, using = "//div[@data-dropdown='p3-dropdown__registrationForm_country']//div[@class='p3-dropdown__button']")
	public WebElement CountryDD;
	
	@FindBy(how = How.XPATH, using = "//input[@value='US']//parent::label")
	public WebElement CountryDDUSVal;
	
	@FindBy(how = How.NAME, using = "phone")
	public WebElement PrimaryPhoneTB;
	
	@FindBy(how = How.NAME, using = "cellphone")
	public WebElement SecondaryPhnTB;
	
	@FindBy(how = How.NAME, using = "email")
	public WebElement EmailAddTB;
	
	@FindBy(how = How.NAME, using = "emailConfirmation")
	public WebElement EmailConfTB;
	
	@FindBy(how = How.NAME, using = "password")
	public WebElement PasswordTB;
	
	@FindBy(how = How.NAME, using = "passwordConfirmation")
	public WebElement ConfirmPwbTB;
	
	@FindBy(how = How.ID, using = "recaptcha-accessible-status")
	public WebElement ReCaptcha;
	
	@FindBy(how = How.ID, using = "cancelRegistrationForm")
	public WebElement RegFormCancelBtn;
	
	@FindBy(how = How.ID, using = "registerFormSave")
	public WebElement RegFormSignUPBtn;
	
	@FindBy(how = How.XPATH, using = "//h4[contains(text(),'Request Access')]")
	public WebElement RequestAccessPopUP;
	
	@FindBy(how = How.XPATH, using = "//p[contains(text(),'Please contact your Business Owner to request access or to learn your company') and contains(text(),'s 6-digit account number')]")
	public WebElement RequestAccessPopUPText;
	
	@FindBy(how = How.XPATH, using = "//h4[contains(text(),'Guest Registration')]")
	public WebElement GuestRegHeading;
	
	@FindBy(how = How.XPATH, using = "//span[@class='p3-signup__form-label form-required-label']")
	public WebElement GuestRegReqLabel;
	
	@FindBy(how = How.XPATH, using = "//span[@class='p3-request-message']")
	public WebElement GuestRegLabel;
	
	@FindBy(how = How.XPATH, using = "//span[contains(text(),'m interested in becoming a LiftMaster partner. Please check this box if you') and contains(text(),'d like our Sales team to reach out to you')]")
	public WebElement GuestRegInterestedMsg;
	
	@FindBy(how = How.NAME, using = "company")
	public WebElement BusinessNameTB;
	
	@FindBy(how = How.XPATH, using = "//div[@data-dropdown='p3-dropdown__guestRegistrationForm_country']//div[@class='p3-dropdown__button']")
	public WebElement GuestCountryDD;
	
	@FindBy(how = How.NAME, using = "line1")
	public WebElement GuestLine1TB;
	
	@FindBy(how = How.NAME, using = "line2")
	public WebElement GuestLine2TB;
	
	@FindBy(how = How.NAME, using = "townCity")
	public WebElement GuestCityTB;
	
	@FindBy(how = How.XPATH, using = "//div[@data-dropdown='p3-dropdown__guestRegistrationForm_state']//div[@class='p3-dropdown__button']")
	public WebElement GuestStateDD;
	
	@FindBy(how = How.XPATH, using = "//input[@value='US-AZ']//parent::label")
	public WebElement GuestStateDDVal;
	
	@FindBy(how = How.NAME, using = "postcode")
	public WebElement GuestPostCodeTB;
	
	@FindBy(how = How.ID, using = "cancelRegistrationForm")
	public WebElement GuestCancelBtn;
	
	@FindBy(how = How.ID, using = "registerFormSave")
	public WebElement GuestSaveBtn;
				
	@FindBy(how = How.NAME, using = "cellPhone")
	public WebElement GuestSecondaryPhnTB;

	@FindBy(how = How.XPATH, using = "/html/body/div[2]/form/div[3]/div[1]/input")
	public WebElement userNameSpanish;
	/*
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;
	
	@FindBy(how = How.XPATH, using = "")
	public WebElement ;*/
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(this.driver, this);
	}
}
