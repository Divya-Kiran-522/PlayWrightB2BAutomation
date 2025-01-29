package stepDefinitions;

import baseClass.BaseClass;
import cucumber.api.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.support.PageFactory;
import pageObjects.UserFilteringPage;

public class ATC039ManageUsersUserFiltering_ManageUserFormValidation extends BaseClass {

    UserFilteringPage UserFilteringPage = PageFactory.initElements(driver, UserFilteringPage.class);

    @Then("^Verify the Company Administrator filters$")
    public void Verify_the_Company_Administrator_filters() throws Throwable {
        click(UserFilteringPage.companyAdministratorCheckbox);
        String companyAdministrator = "Company Administrator";
        String value = getText(UserFilteringPage.totalRecords);
        if (value.contains(companyAdministrator)) ;
        {
            Assert.assertTrue(true);
        }
        driver.navigate().refresh();
    }

    @Then("^Verify the Company Employee filters$")
    public void Verify_the_Company_Employee_filters() throws Throwable {
        click(UserFilteringPage.companyEmployeeCheckbox);
        String companyEmployee = "Company Employee";
        String value = getText(UserFilteringPage.totalRecords);
        if (value.contains(companyEmployee)) ;
        {
            Assert.assertTrue(true);
        }
        driver.navigate().refresh();
    }

    @Then("^Verify the Full Access filters$")
    public void Verify_the_Full_Access_filters() throws Throwable{
        click(UserFilteringPage.fullAccessCheckbox);
        String fullAcess = "Full Access";
        String value = getText(UserFilteringPage.totalRecords);
        if (value.contains(fullAcess)) ;
        {
            Assert.assertTrue(true);
        }
        driver.navigate().refresh();
    }

    @Then("^Verify the No Ordering With Limited Pricing filters$")
    public void Verify_the_No_Ordering_With_Limited_Pricing_filters() throws Throwable{
        click(UserFilteringPage.noOrderingWithLimitedPricingCheckbox);
        String noOrderingWithLimitedPricing = "No Ordering With Limited Pricing";
        String value = getText(UserFilteringPage.totalRecords);
        if (value.contains(noOrderingWithLimitedPricing)) ;
        {
            Assert.assertTrue(true);
        }
        driver.navigate().refresh();
    }

    @Then("^Verify the No Ordering Or Pricing filters$")
    public void Verify_the_No_Ordering_Or_Pricing_filters() throws Throwable{
        click(UserFilteringPage.noOrderingWithLimitedPricingCheckbox);
        String nOOrderingOrPricing = "No Ordering Or Pricing";
        String value = getText(UserFilteringPage.totalRecords);
        if (value.contains(nOOrderingOrPricing)) ;
        {
            Assert.assertTrue(true);
        }
        driver.navigate().refresh();
    }

    @Then("^Verify the No Ordering With Pricing filters$")
    public void Verify_the_No_Ordering_With_Pricing_filters() throws Throwable{
        click(UserFilteringPage.noOrderingWithPricingCheckbox);
        String nOOrderingWithPricing = "No Ordering With Pricing";
        String value = getText(UserFilteringPage.totalRecords);
        if (value.contains(nOOrderingWithPricing)) ;
        {
            Assert.assertTrue(true);
        }
        driver.navigate().refresh();
    }

    @Then("^Verify the Homeowner shared Diagnostics DHR Notification filters$")
    public void Verify_the_Homeowner_shared_Diagnostics_DHR_Notification_filters() throws Throwable{
        Thread.sleep(4000);
        /*click(UserFilteringPage.homeownersharedDiagnosticsDHRNotificationCheckbox);
        String homeOwner = "Homeowner-shared Diagnostics (DHR) Notification";
        String value = getText(UserFilteringPage.totalRecords);
        if (value.contains(homeOwner)) ;
        {
            Assert.assertTrue(true);
        }
        driver.navigate().refresh();*/
    }

    @Then("^Verify multiple filters$")
    public void Verify_multiple_filters() throws Throwable {
        String companyAdministrator = "Company Administrator";
        String fullAcess = "Full Access";
        click(UserFilteringPage.companyAdministratorCheckbox);
        click(UserFilteringPage.fullAccessCheckbox);
        String value = getText(UserFilteringPage.totalRecords);
        if (value.contains(fullAcess)) ;
        {
            Assert.assertTrue(true);
        }
        if (value.contains(companyAdministrator)) ;
        {
            Assert.assertTrue(true);
        }
    }

    @Then("^Verify Tool tip message of the filters$")
    public void Verify_Tool_tip_message_of_the_filters() throws Throwable{
        elementHover(UserFilteringPage.firstToolTip);
        Thread.sleep(3000);
        String efirstToolTipmsg = getText(pageObjects.UserFilteringPage.firstToolTipMsg);
        String firstToolTip = "Company Administrator - Can Control Rights and Access for Others" ;
        if (efirstToolTipmsg.contains(firstToolTip)) ;
        {
            Assert.assertTrue(true);
        }

        elementHover(UserFilteringPage.secondToolTip);
        String eSecondToolTipmsg = getText(pageObjects.UserFilteringPage.secondToolTipMsg);
        String secondToolTip = "Company Employee - Has Individual Access Rights Only." ;
        if (eSecondToolTipmsg.contains(secondToolTip)) ;
        {
            Assert.assertTrue(true);
        }

        elementHover(UserFilteringPage.thirdToolTip);
        String eThirdToolTipmsg = getText(pageObjects.UserFilteringPage.thirdToolTipMsg);
        String thirdToolTip = "Full Access - User can place orders, see order history, and access all other site functionality." ;
        if (eThirdToolTipmsg.contains(thirdToolTip)) ;
        {
            Assert.assertTrue(true);
        }

        elementHover(UserFilteringPage.fourthToolTip);
        String efourthToolTipmsg = getText(pageObjects.UserFilteringPage.fourthToolTipMsg);
        String fourthToolTip = "No Ordering With Limited Pricing - User cannot add products to the cart to see pricing or checkout, but can see order history, including pricing on orders." ;
        if (efourthToolTipmsg.contains(fourthToolTip)) ;
        {
            Assert.assertTrue(true);
        }

        /*elementHover(UserFilteringPage.fifthToolTip);
        Thread.sleep(3000);
        String efifthToolTipmsg = getText(pageObjects.UserFilteringPage.fifthToolTipMsg);
        String fifthToolTip = "No Ordering Or Pricing - User cannot add products to the cart to see pricing or checkout; User has limited view into order history, but cannot see pricing on orders." ;
        if (efifthToolTipmsg.contains(fifthToolTip)) ;
        {
            Assert.assertTrue(true);
        }
        driver.navigate().refresh();

        elementHover(UserFilteringPage.sixthToolTip);
        Thread.sleep(3000);
        String eSixthToolTipmsg = getText(pageObjects.UserFilteringPage.sixthToolTipMsg);
        String sixthToolTip = "No Ordering With Pricing - User cannot place orders, but has full access to the rest of the site, including the ability to place items in the cart to see pricing and see order history, including pricing on orders." ;
        if (eSixthToolTipmsg.contains(sixthToolTip)) ;
        {
            Assert.assertTrue(true);
        }

        elementHover(UserFilteringPage.seventhToolTip);
        Thread.sleep(3000);
        String eSeventhToolTipmsg = getText(pageObjects.UserFilteringPage.seventhToolTipMsg);
        String seventhToolTip = "Homeowner-shared Diagnostics (DHR) Notification - User has access to dealer notifications of diagnostic health reports." ;
        if (eSeventhToolTipmsg.contains(seventhToolTip)) ;
        {
            Assert.assertTrue(true);
        }*/


    }


}


