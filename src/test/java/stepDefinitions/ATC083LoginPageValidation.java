package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjects.HomePage;
import pageObjects.LoginPage;

public class ATC083LoginPageValidation extends BaseClass {
	LoginPage loginPage = new LoginPage();
	HomePage homePage = new HomePage();

	@Given("^User is on Login Page$")
	public void user_is_on_Login_Page() throws Throwable {
		page.navigate(configFileReader.getApplicationUrl()+"logout");
	}

	@Then("^Verify web elements in sign in modal$")
	public void verify_web_elements_in_sign_in_modal() throws Throwable {
		page.waitForTimeout(3000);
		isElementDisplayed(loginPage.PartnerAccountSignInHeader, true);
		isElementDisplayed(loginPage.userName,true);
		isElementDisplayed(loginPage.password,true);
		isElementDisplayed(loginPage.signinButton,true);
		isElementDisplayed(loginPage.RememberMeCheckBox,true);
		isElementDisplayed(loginPage.ForgotPasswordButton,true);
		page.waitForTimeout(2000);
		page.reload();
	}

	@Then("^Verify signup now link$")
	public void verify_signup_now_link() throws Throwable {
		page.waitForTimeout(2000);
		ScrollToElement(loginPage.SignUpLabel);
		isElementDisplayed(loginPage.SignUpLabel, true);
		isElementDisplayed(loginPage.LMAccountNumberFeild, true);
		isElementDisplayed(loginPage.StartSignUpBtn, true);
		isElementDisplayed(loginPage.AuthorizedLMPartnerBtn, true);
		isElementDisplayed(loginPage.IamonlyinterestedBtn, true);


	}

	@Then("^Verify header and footer is displayed in login page$")
	public void verify_header_and_footer_is_displayed_in_login_page() throws Throwable {
	    ScrollToElement(homePage.PrivacyPolicyFooterLink);
	    isElementDisplayed(homePage.PrivacyPolicyFooterLink, true);
	    isElementDisplayed(homePage.PartnerSupportFooterLink, true);
	    isElementDisplayed(homePage.FooterCopyright, true);
	    isElementDisplayed(homePage.FooterFaceboobLink, true);
	    isElementDisplayed(homePage.FooterTwitterLink, true);
	    isElementDisplayed(homePage.FooterInstagramLink, true);
	    isElementDisplayed(homePage.FooterYouTubeLink, true);
	}

	@Then("^Clicks on forgot Password Link$")
	public void clicks_on_forgot_Password_Link() throws Throwable {
		page.waitForTimeout(3000);
		isElementDisplayed(loginPage.ForgotPasswordButton, true);
		jsClick(loginPage.ForgotPasswordButton);
		page.waitForTimeout(6000);
	}

	@Then("^Verify web elements of forgot password PopUP$")
	public void verify_web_elements_of_forgot_password_PopUP() throws Throwable {
		page.waitForTimeout(2000);
		isElementDisplayed(loginPage.ForgotPwdPopupHeader, true);
	    isElementDisplayed(loginPage.ForgotPwdPopupReqLabel, true);
	    isElementDisplayed(loginPage.ForgotPwdPopupText, true);
	    isElementDisplayed(loginPage.EmailAdd, true);
	    isElementDisplayed(loginPage.ForgotPwdSendEmailBtn, true);
	    isElementDisplayed(loginPage.ForgotPwdCancelBtn, true);
		page.reload();
	}

	@Then("^Clicks on sign up now Link$")
	public void clicks_on_sign_up_now_Link() throws Throwable {
		//click(loginPage.acceptBrowser);
		page.waitForTimeout(3000);
		isElementDisplayed(loginPage.LMAccountNumberFeild, true);
		sendKeys(loginPage.LMAccountNumberFeild,"111003");
		page.waitForTimeout(3000);
		click(loginPage.StartSignUpActiveBtn);
	}

	@Then("^User clicks on interested ordering parts accessories Link$")
	public void User_clicks_on_interested_ordering_parts_accessories_Link() throws Throwable {
		//click(loginPage.acceptBrowser);
		page.waitForTimeout(3000);
		isElementDisplayed(loginPage.IamonlyinterestedBtn, true);
		page.waitForTimeout(3000);
		click(loginPage.IamonlyinterestedBtn);
	}

	@Then("^Verify web elements in Registration Page$")
	public void verify_web_elements_in_Registration_Page() throws Throwable {
		isElementDisplayed(loginPage.RegisterSplashPageHeading, true);
	}

	@Then("^user fills all mandatory fields in partner registration page$")
	public void user_fills_all_mandatory_fields_in_partner_registration_page() throws Throwable {
		sendKeys(loginPage.PostalCodeTB, "60523");
		sendKeys(loginPage.FNameandLName, "Automation User");
		jsClick(loginPage.PositionDD);
		isElementDisplayed(loginPage.PositionDDOwnerVal, true);
		isElementDisplayed(loginPage.PositionDDPurchasingVal, true);
		isElementDisplayed(loginPage.PositionDDSalesVal, true);
		isElementDisplayed(loginPage.PositionDDBranchVal, true);
		isElementDisplayed(loginPage.PositionDDMarketingVal, true);
		isElementDisplayed(loginPage.PositionDDServiceVal, true);
		isElementDisplayed(loginPage.PositionDDTechVal, true);
		jsClick(loginPage.PositionDDOwnerVal);
		jsClick(loginPage.CountryDD);
		jsClick(loginPage.CountryDDUSVal);
		sendKeys(loginPage.PrimaryPhoneTB, "1234567890");
		sendKeys(loginPage.SecondaryPhnTB, "1234567890");
		sendKeys(loginPage.EmailAddTB, "Automation12345@mailinator.com");
		sendKeys(loginPage.EmailConfTB, "Automation12345@mailinator.com");
		sendKeys(loginPage.PasswordTB, "Test@123");
		sendKeys(loginPage.ConfirmPwbTB, "Test@123");
		ScrollToElement(loginPage.FNameandLName);
		// isElementDisplayed(loginPage.ReCaptcha, true);
		click(loginPage.PrimaryPhoneTB);
		isElementDisplayed(loginPage.RegFormCancelBtn, true);
		isElementDisplayed(loginPage.RegFormSignUPBtn, true);
		loginPage.RegFormSignUPBtn.isEnabled();
	}

	@Then("^user enters email address in forgot password text box$")
	public void user_enters_email_address_in_forgot_password_text_box() throws Throwable {
		isElementDisplayed(loginPage.ForgotPasswordDialougebox,true);
		page.waitForTimeout(2000);
		isElementDisplayed(loginPage.EmailAdd,true);
		page.waitForTimeout(2000);
		sendKeys(loginPage.EmailAdd, "automationusercacc@mailinator.com");
		page.waitForTimeout(2000);
		jsClick(loginPage.ForgotPwdPopupHeader);
	}

	@Then("^clicks on send email$")
	public void clicks_on_send_email() throws Throwable {

		jsClick(loginPage.ForgotPwdSendEmailBtn);
	}

	@Then("^user enters chamberlain email address in forgot password text box$")
	public void user_enters_chamberlain_email_address_in_forgot_password_text_box() throws Throwable {
		sendKeys(loginPage.EmailAdd, "divya.kiran@chamberlain.com");
		isElementDisplayed(loginPage.ForgotPwdPopupHeader, true);
		click(loginPage.ForgotPwdPopupHeader);
	}

	@Then("^verifies forgotten password email receipt and navigate to mail body$")
	public void verifies_forgotten_password_email_receipt_and_navigate_to_mail_body() throws Throwable {
		isElementDisplayed("(//td[contains(text(),'Forgotten Password')])[1]", true);
		click("(//td[contains(text(),'Forgotten Password')])[1]");
	}

	@Then("^verifies web elements in email confirmation body for forgot password email$")
	public void verifies_web_elements_in_email_confirmation_body_for_forgot_password_email() throws Throwable {
		page.waitForTimeout(3000);
		isElementDisplayed("//span[contains(text(),'reset your password')][1]", true);
		try {
			page.evaluate("(el) => el.scrollIntoView(true)", page.locator("xpath=//span[contains(text(),'reset your password')][1]").elementHandle());
		} catch (Exception e) {
			e.printStackTrace();
			page.navigate(configFileReader.getApplicationUrl());
		}
		isElementDisplayed("//a[contains(text(),'RESET MY PASSWORD')]", true);
		isElementDisplayed("//a[contains(text(),'login page')]", true);
		try {
			page.evaluate("(el) => el.scrollIntoView(true)", page.locator("xpath=//span[contains(text(),'300 Windsor Drive Oak Brook, IL')]").elementHandle());
		} catch (Exception e) {
			e.printStackTrace();
			page.navigate(configFileReader.getApplicationUrl());
		}
		isElementDisplayed("//span[contains(text(),'2024 The Chamberlain Group LLC')]", true);
		isElementDisplayed("//span[contains(text(),'300 Windsor Drive Oak Brook, IL')]", true);
		page.navigate(configFileReader.getApplicationUrl());
	}
}
