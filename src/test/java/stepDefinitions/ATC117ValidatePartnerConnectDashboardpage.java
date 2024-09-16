package stepDefinitions;

import cucumber.api.java.en.Given;
import gherkin.lexer.Th;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import pageObjects.DashBoardPage;
import pageObjects.LoginPage;
import pageObjects.PDPPage;

import javax.swing.*;

public class ATC117ValidatePartnerConnectDashboardpage extends BaseClass {

	Actions action = new Actions(driver);
	LoginPage loginpage = PageFactory.initElements(driver, LoginPage.class);
	DashBoardPage dashBoardPage = PageFactory.initElements(driver, DashBoardPage.class);
	Actions actions = new Actions(driver);

	@Given("^User will log in as Partner Connect Dashboard Term user$")
	public void user_will_log_in_as_Partner_Connect_Dashboard_Term_user() throws Throwable {
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
		sendKeys(loginpage.userName, "uat-tompeel@uat-entryproducts.com");
		sendKeys(loginpage.password, "12341234");
		jsClick(loginpage.signinButton);
	}

	@Then("^User navigates to Dashboard page$")
	public void user_navigates_to_Dashboard_page() throws Throwable {
		driver.navigate().to(configFileReader.getApplicationUrl()+"dashboard");
	}

	@Then("^user verifies web elements of Dashboard Page$")
	public void user_verifies_web_elements_of_Dashboard_Page() throws Throwable {
		Thread.sleep(5000);
		jsClick(dashBoardPage.DashboardClosepopup);

	}

	@Then("^User validateds Residential Dashboard webelements$")
	public void user_validateds_Residential_Dashboard_webelements() throws Throwable {

	}

	@Then("^User clicks on Commercial Darshboard$")
	public void user_clicks_on_Commercial_Darshboard() throws Throwable {

	}

	@Then("^User validateds Commercial Dashboard webelements$")
	public void user_validateds_Commercial_Dashboard_webelements() throws Throwable {

	}

	@Then("^User clicks on Rebate Achievement Dashboard$")
	public void user_clicks_on_Rebate_Achievement_Dashboard() throws Throwable {

	}

	@Then("^User validateds Rebate Achievement Dashboard webelements$")
	public void user_validateds_Rebate_Achievement_Dashboard_webelements() throws Throwable {

	}

	@Given("^User will log in as Free Freight Dashboard Term user$")
	public void user_will_log_in_as_Free_Freight_Dashboard_Term_user() throws Throwable {
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
		sendKeys(loginpage.userName, "uat-tompeel@uat-entryproducts.com");
		sendKeys(loginpage.password, "12341234");
		jsClick(loginpage.signinButton);
	}

	@Then("^User navigates to Free Freight page$")
	public void user_navigates_to_Free_Freight_page() throws Throwable {
		driver.navigate().to(configFileReader.getApplicationUrl()+"incentivesfreefreight");

	}

	@Then("^user verifies web elements of Free Freight Page$")
	public void user_verifies_web_elements_of_Free_Freight_Page() throws Throwable {

	}

	@Given("^User will log in as Volume Discount Dashboard Term user$")
	public void user_will_log_in_as_Volume_Discount_Dashboard_Term_user() throws Throwable {
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
		sendKeys(loginpage.userName, "uat-tompeel@uat-entryproducts.com");
		sendKeys(loginpage.password, "12341234");
		jsClick(loginpage.signinButton);
	}

	@Then("^User navigates to Volume Discount page$")
	public void user_navigates_to_Volume_Discount_page() throws Throwable {
		driver.navigate().to(configFileReader.getApplicationUrl()+"incentivesvolumediscount");

	}

	@Then("^user verifies web elements of Volume Discount Page$")
	public void user_verifies_web_elements_of_Volume_Discount_Page() throws Throwable {

	}

	@Given("^User will log in as Myq Rewards Dashboard Term user$")
	public void user_will_log_in_as_Myq_Rewards_Dashboard_Term_user() throws Throwable {
		driver.navigate().to(configFileReader.getApplicationUrl()+"logout");
		pageLoadTimeout();
		actions.moveToElement(loginpage.loginform).click();
		driver.switchTo().frame("loginForm");
		sendKeys(loginpage.userName, "uat-tompeel@uat-entryproducts.com");
		sendKeys(loginpage.password, "12341234");
		jsClick(loginpage.signinButton);
	}

	@Then("^User navigates to Myq Rewards page$")
	public void user_navigates_to_Myq_Rewards_page() throws Throwable {
		//driver.navigate().to(configFileReader.getApplicationUrl()+"incentivesvolumediscount");

	}

	@Then("^user verifies web elements of Myq Rewards Page$")
	public void user_verifies_web_elements_of_Myq_Rewards_Page() throws Throwable {

	}



	}