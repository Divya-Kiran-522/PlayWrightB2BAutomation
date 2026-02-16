package stepDefinitions;

import baseClass.BaseClass;
import pageObjects.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class EstimatedShiptoDate extends BaseClass {
    BackOfficePage backOfficePage = new BackOfficePage();
    LoginPage loginpage = new LoginPage();
    CartPage cartPage = new CartPage();
    CheckoutPage checkoutPage = new CheckoutPage();
    OrderConfirmationPage orderConfirmationPage = new OrderConfirmationPage();

    OrderHistoryDetailsPage orderhistory = new OrderHistoryDetailsPage();
    String ordernumber;
    @Given("^User will navigate to SAP Backoffice$")
    public void user_will_navigate_to_SAP_Backoffice() throws Throwable {
        page.navigate("https://partner-qa2adm.liftmaster.com/backoffice/login.zul?");
        pageLoadTimeout();
    }

    @Given("^User will log in as Single Ship to US registered Payment Term user$")
    public void user_will_log_in_as_Single_Ship_to_US_registered_Payment_Term_user() throws Throwable {
        page.navigate(configFileReader.getApplicationUrl()+"logout");
        pageLoadTimeout();
        jsClick(loginpage.loginform);
        sendKeys(loginpage.userName, "automationsingleshiptouspt@mailinator.com");
        sendKeys(loginpage.password, "12341234");
        jsClick(loginpage.signinButton);

    }

    @Given("^User will log in as Single Ship to CA registered Payment Term user$")
    public void user_will_log_in_as_Single_Ship_to_CA_registered_Payment_Term_user() throws Throwable {
        page.navigate(configFileReader.getApplicationUrl()+"logout");
        pageLoadTimeout();
        jsClick(loginpage.loginform);
        sendKeys(loginpage.userName, "automationsinglecashipto@mailinator.com");
        sendKeys(loginpage.password, "12341234");

        jsClick(loginpage.signinButton);
    }

    @Given("^User will log in as Single Ship to US CC user$")
    public void user_will_log_in_as_Single_Ship_to_US_CC_user() throws Throwable {
        page.navigate(configFileReader.getApplicationUrl()+"logout");
        pageLoadTimeout();
        jsClick(loginpage.loginform);
        sendKeys(loginpage.userName, "automationuseruscc@mailinator.com");
        sendKeys(loginpage.password, "12341234");

        jsClick(loginpage.signinButton);
    }

    @Given("^User will log in as Multiple Sold to US CC user$")
    public void user_will_log_in_as_Multiple_Sold_to_US_CC_user() throws Throwable {
        page.navigate(configFileReader.getApplicationUrl()+"logout");
        pageLoadTimeout();
        jsClick(loginpage.loginform);
        sendKeys(loginpage.userName, "uat-justinaysse@uat-doorpros.net");
        sendKeys(loginpage.password, "12341234");

        jsClick(loginpage.signinButton);
    }

    @Given("^User will log in as Multiple Sold to CA CC user$")
    public void user_will_log_in_as_Multiple_Sold_to_CA_CC_user() throws Throwable {
        page.navigate(configFileReader.getApplicationUrl()+"logout");
        pageLoadTimeout();
        jsClick(loginpage.loginform);
        sendKeys(loginpage.userName, "uat-jshomeltd@uat-gmail.com");
        sendKeys(loginpage.password, "12341234");

        jsClick(loginpage.signinButton);
    }


    @Given("^User will log in as Multiple Sold to CA PT user$")
    public void user_will_log_in_as_Multiple_Sold_to_CA_PT_user() throws Throwable {
        page.navigate(configFileReader.getApplicationUrl()+"logout");
        pageLoadTimeout();
        jsClick(loginpage.loginform);
        sendKeys(loginpage.userName, "uat-braydeng@uat-dor-co.com");
        sendKeys(loginpage.password, "12341234");
        jsClick(loginpage.signinButton);
    }

    @Given("^User will log in as Multiple Sold to US PT user$")
    public void user_will_log_in_as_Multiple_Sold_to_US_PT_user() throws Throwable {
        page.navigate(configFileReader.getApplicationUrl()+"logout");
        pageLoadTimeout();
        jsClick(loginpage.loginform);
        sendKeys(loginpage.userName, "uat-marvinallan@uat-madconc.com");
        sendKeys(loginpage.password, "12341234");
        jsClick(loginpage.signinButton);
    }
    @Then("^User will log in to SAP Backoffice as admin$")
    public void user_will_log_in_to_SAP_Backoffice_as_admin() throws Throwable {
        isElementDisplayed(backOfficePage.UsernameLabel, true);
        sendKeys(backOfficePage.UsernameTextFeild, "dkiran.admin");
        isElementDisplayed(backOfficePage.PasswordLabel,true);
        sendKeys(backOfficePage.PasswordTextFeild, "12341234");
        jsClick(backOfficePage.LoginButton);
    }

    @Then("^Users clicks on Admin Property$")
    public void users_clicks_on_Admin_Property() throws Throwable {
        jsClick(backOfficePage.Propertiestab);
        page.waitForTimeout(5000);
        jsClick(backOfficePage.Adminproperty);
    }

    @Then("^user search for admin property \"([^\"]*)\"$")
    public void user_search_for_admin_property(String arg1) throws Throwable {
        jsClick(backOfficePage.SAPAdvanceSearchCTA);
        sendKeys(backOfficePage.Advancesearchvaluecontains, "Contains");
        page.waitForTimeout(2000);
        sendKeys(backOfficePage.BackofficeSearch, arg1);
        page.waitForTimeout(3000);
        jsClick(backOfficePage.BackofficeSearchCTA);
    }

    @Then("^user validates the value$")
    public void user_validates_the_value() throws Throwable {
        page.waitForTimeout(4000);
        jsClick(backOfficePage.Estconfig);
        isElementDisplayed(backOfficePage.EstValue,true);
        String Text = getText(backOfficePage.EstValue);
        if(Text.contains("True")){
            jsClick(backOfficePage.SAPLogout);
        }else
            sendKeys(backOfficePage.EstValue, "False");
    }

    @Then("^user will logout from the backoffice$")
    public void user_will_logout_from_the_backoffice() throws Throwable {
        jsClick(backOfficePage.SAPLogout);
        page.navigate(configFileReader.getApplicationUrl());
    }

    @Given("^User is on cart page$")
    public void user_is_on_cart_page() throws Throwable {
        page.waitForTimeout(3000);
        isElementDisplayed(cartPage.CartPageTitle,true);

    }

    @Given("^User Validates Estimated ship to message on cart page$")
    public void user_Validates_Estimated_ship_to_message_on_cart_page() throws Throwable {
        isElementDisplayed(cartPage.Estdatemessage,true);
    }

    @Then("^User Select the shipto value from dropdown$")
    public void user_Select_the_shipto_value_from_dropdown() throws Throwable {
        isElementDisplayed(cartPage.SoldtoText,true);
        selectByValue(cartPage.SelectShipTo,1);
        page.waitForTimeout(3000);
        jsClick(cartPage.SoldtoUpdateCTA);
    }

    @Given("^User Validates Estimated ship to on cart page$")
    public void user_Validates_Estimated_ship_to_on_cart_page() throws Throwable {
      page.waitForTimeout(2000);
      isElementDisplayed(cartPage.EstShiptodate,true);

    }

    @Given("^User is on Checkout page$")
    public void user_is_on_Checkout_page() throws Throwable {
        isElementDisplayed(checkoutPage.Checkoutpageheader,true);
    }

    @Then("^User Validates Estimated ship to date in Review order section$")
    public void user_Validates_Estimated_ship_to_date_in_Review_order_section() throws Throwable {
        isElementDisplayed(checkoutPage.EstShipdate,true);
    }

    @Given("^User is on Order Confirmation page$")
    public void user_is_on_Order_Confirmation_page() throws Throwable {
        isElementDisplayed(orderConfirmationPage.Orderconfirmationpageheader,true);
    }

    @Given("^User Validates Estimated ship to date on order confirmation page$")
    public void user_Validates_Estimated_ship_to_date_on_order_confirmation_page() throws Throwable {
        isElementDisplayed(orderConfirmationPage.EstShipdate,true);
    }

    @Given("^User is on Order details page$")
    public void user_is_on_Order_details_page() throws Throwable {
        isElementDisplayed(orderConfirmationPage.OrderConfMessageText, true);
        String messageconf = getText(orderConfirmationPage.OrderConfMessageText);
        String[] messageConfsplit = messageconf.split(" ");
        String ordernumberindex = messageConfsplit[3];
        ordernumber = ordernumberindex.substring(1);
        page.waitForTimeout(10000);
        page.navigate("/my-account/order/"+ordernumber);
        pageLoadTimeout();
    }

    @Given("^User validates all elements in order details page$")
    public void user_validates_all_elements_in_order_details_page() throws Throwable {
        isElementDisplayed(orderhistory.OrderHistoryLink,true);
        isElementDisplayed(orderhistory.OrderDetailsOrderNumberTitle,true);
        isElementDisplayed(orderhistory.OrderedDateText,true);
        isElementDisplayed(orderhistory.DeliveryAddressTitle,true);
        isElementDisplayed(orderhistory.DeliveryMethodsVal,true);
        isElementDisplayed(orderhistory.InvoiceTitle,true);
        isElementDisplayed(orderhistory.OrderDetailsCardProductNameLink,true);
        isElementDisplayed(orderhistory.OrderDetailsProductSummary,true);
        isElementDisplayed(orderhistory.OrderHistoryDetailJobeNameTitel,true);
        isElementDisplayed(orderhistory.JobeNameAttributeVal,true);
        isElementDisplayed(orderhistory.EachProdPriceAttributeVal,true);
        isElementDisplayed(orderhistory.TotProdPriceAttributeVal,true);
        isElementDisplayed(orderhistory.ReturnItemsLink,true);
    }

    @Given("^User Validates Estimated ship to date in order details page$")
    public void user_Validates_Estimated_ship_to_date_in_order_details_page() throws Throwable {
     isElementDisplayed(orderhistory.EstShiptodate,true);
    }
}
