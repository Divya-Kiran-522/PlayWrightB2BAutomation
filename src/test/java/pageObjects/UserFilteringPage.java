package pageObjects;

import baseClass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserFilteringPage extends BaseClass {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Manage Users')]")
    public static WebElement Manageuser;

    @FindBy(how = How.XPATH, using = "//*[@class='p3-account__nav-item p3-nav_item-active']")
    public static WebElement verifyTitleMU;

    @FindBy(how = How.XPATH, using = "//*[@class='manage-users__text-total-records']")
    public static WebElement verifyNoOfrecords;

    @FindBy(how = How.XPATH, using = "//*[@class='manage-users__header-search-results manage-users__utils-align-center js-manage-users-counter-active-text']")
    public static WebElement verifyNoOfrecordsDisplayingPerPage;

    @FindBy(how = How.XPATH, using = "//*[@id='manage-users__tab-active']")
    public static WebElement verifyActiveTab;

    @FindBy(how = How.XPATH, using = "//span[@id='manage-users__tab-inactive']")
    public static WebElement verifyInactiveTab;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Records')]")
    public static WebElement totalRecords;

    @FindBy(how = How.XPATH, using = "//*[@id='account-form__email']")
    public static WebElement loggedInUserAccNo;

    @FindBy(how = How.XPATH, using = "(//img[@alt='*'])[9]")
    public static WebElement firstThreeDot;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Edit')]")
    public static WebElement editButton;

    @FindBy(how = How.XPATH, using = "//*[@data-id-key='manageUserForm_account']")
    public static WebElement registeredAccountDetails;

    @FindBy(how = How.XPATH, using = "//*[@class='manage-users__utils-align-center manage-users__user-table-name-cell']")
    public static WebElement firstColumnName;

    @FindBy(how = How.XPATH, using = "//*[@class='manage-users__utils-align-center manage-users__user-table-role-cell']")
    public static WebElement secondColumnName;

    @FindBy(how = How.XPATH, using = "//*[@class='manage-users__utils-align-center manage-users__user-table-rights-cell']")
    public static WebElement thirdColumnName;

    @FindBy(how = How.XPATH, using = "//*[@class='manage-users__utils-align-center manage-users__user-table-dhr-cell']")
    public static WebElement fourthColumnName;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[2]/div[1]/div[1]/div[1]/div[1]/span[2]")
    public static WebElement userName;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[2]/div[1]/div[1]/div[1]/div[1]/span[3]")
    public static WebElement userEmail;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/span[2]")
    public static WebElement userRole;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[2]/div[1]/div[1]/div[1]/div[3]/span[2]")
    public static WebElement userAccess;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[2]/div[1]/div[1]/div[1]/div[4]/span[2]")
    public static WebElement userDHR;

    @FindBy(how = How.XPATH, using = "//*[contains(@id,'onetrust-button-group-parent')]")
    public static WebElement showMore;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[1]/div[2]/input")
    public static WebElement checkbox;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[2]/div[1]/div/span")
    public static WebElement expectedText;

    @FindBy(how = How.XPATH, using = "//*[contains(@id,'userSearchTerm')]")
    public static WebElement searchField;

    @FindBy(how = How.XPATH, using = "//*[contains(@id,'submitUserSearchButton')]")
    public static WebElement applyButton;

    @FindBy(how = How.XPATH, using = "//span[@class='manage-users__text-facets-title'][normalize-space()='User Role']")
    public static WebElement userRoleFilter;

    @FindBy(how = How.XPATH, using = "//span[@class='manage-users__text-facets-title'][normalize-space()='Access Rights']")
    public static WebElement accessRightsFilter;

    @FindBy(how = How.XPATH, using = "//span[@class='manage-users__text-facets-title'][normalize-space()='Features Enabled']")
    public static WebElement featuresEnabledFilter;

    @FindBy(how = How.XPATH, using = "//lablel[@class='manage-users__facets-entry-title'][normalize-space()='Company Administrator']")
    public static WebElement companyAdministratorFilterValue;

    @FindBy(how = How.XPATH, using = "//div[@class='manage-users_flex-container manage-users__facets-entry']//lablel[@class='manage-users__facets-entry-title'][normalize-space()='Company Employee']")
    public static WebElement companyEmployeeFilterValue;

    @FindBy(how = How.XPATH, using = "//div[@class='manage-users_flex-container manage-users__facets-entry']//lablel[@class='manage-users__facets-entry-title'][normalize-space()='Full Access']")
    public static WebElement fullAccessFiltervalue;

    @FindBy(how = How.XPATH, using = "//div[@class='manage-users_flex-container manage-users__facets-entry']//lablel[@class='manage-users__facets-entry-title'][normalize-space()='No Ordering With Limited Pricing']")
    public static WebElement NoOrderingWithLimitedPricingFilterValue;

    @FindBy(how = How.XPATH, using = "//div[@class='manage-users_flex-container manage-users__facets-entry']//lablel[@class='manage-users__facets-entry-title'][normalize-space()='No Ordering Or Pricing']")
    public static WebElement NoOrderingOrPricingFilterValue;

    @FindBy(how = How.XPATH, using = "//div[@class='manage-users_flex-container manage-users__facets-entry']//lablel[@class='manage-users__facets-entry-title'][normalize-space()='No Ordering With Pricing']")
    public static WebElement NoOrderingWithPricingFilterValue;

    @FindBy(how = How.XPATH, using = "//div[@class='manage-users_flex-container manage-users__facets-entry']//lablel[@class='manage-users__facets-entry-title'][normalize-space()='Homeowner-shared Diagnostics (DHR) Notification']")
    public static WebElement homeownersharedDiagnosticsDHRNotificationFilterValue;

    @FindBy(how = How.XPATH, using = "//div[@class='manage-users_flex-container manage-users__facets-entry']//input[@id='company-administrator-role']")
    public static WebElement companyAdministratorCheckbox;

    @FindBy(how = How.XPATH, using = "//div[@class='manage-users_flex-container manage-users__facets-entry']//input[@id='company-employee-role']")
    public static WebElement companyEmployeeCheckbox;

    @FindBy(how = How.XPATH, using = "//div[@class='manage-users_flex-container manage-users__facets-entry']//input[@id='full-access']")
    public static WebElement fullAccessCheckbox;

    @FindBy(how = How.XPATH, using = "//div[@class='manage-users_flex-container manage-users__facets-entry']//input[@id='no-ordering-with-limited-pricing']")
    public static WebElement noOrderingWithLimitedPricingCheckbox;

    @FindBy(how = How.XPATH, using = "//div[@class='manage-users_flex-container manage-users__facets-entry']//input[@id='no-ordering-or-pricing']")
    public static WebElement noOrderingOrPricingCheckbox;

    @FindBy(how = How.XPATH, using = "//div[@class='manage-users_flex-container manage-users__facets-entry']//input[@id='no-ordering-with-pricing']")
    public static WebElement noOrderingWithPricingCheckbox;

    @FindBy(how = How.CSS, using = "#homeowner-shared-diagnostic")
    public static WebElement homeownersharedDiagnosticsDHRNotificationCheckbox;

    @FindBy(how = How.XPATH, using = "(//img[@alt='*'])[2]")
    public static WebElement firstToolTip;

    @FindBy(how = How.XPATH, using = "(//span[normalize-space()='Company Administrator'])[1]")
    public static WebElement firstToolTipMsg;

    @FindBy(how = How.XPATH, using = "(//img[@alt='*'])[3]")
    public static WebElement secondToolTip;

    @FindBy(how = How.XPATH, using = "(//span[@class='manage-users__text-facets-tooltip-primary'][normalize-space()='Company Employee'])[1]")
    public static WebElement secondToolTipMsg;

    @FindBy(how = How.XPATH, using = "(//img[@alt='*'])[4]")
    public static WebElement thirdToolTip;

    @FindBy(how = How.XPATH, using = "(//span[@class='manage-users__text-facets-tooltip-primary'][normalize-space()='Full Access'])[1]")
    public static WebElement thirdToolTipMsg;

    @FindBy(how = How.XPATH, using = "(//img[@alt='*'])[5]")
    public static WebElement fourthToolTip;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'No Ordering With Limited Pricing')]")
    public static WebElement fourthToolTipMsg;

    @FindBy(how = How.XPATH, using = "(//img[@alt='*'])[6]")
    public static WebElement fifthToolTip;

    @FindBy(how = How.XPATH, using = "//body/div[1]/main[1]/section[1]/section[3]/div[2]/div[1]/div[2]/div[4]/div[1]/div[1]/span[1]")
    public static WebElement fifthToolTipMsg;

    @FindBy(how = How.XPATH, using = "(//img[@alt='*'])[7]")
    public static WebElement sixthToolTip;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'No Ordering With Pricing')]")
    public static WebElement sixthToolTipMsg;

    @FindBy(how = How.XPATH, using = "(//img[@alt='*'])[8]")
    public static WebElement seventhToolTip;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Homeowner-shared Diagnostics (DHR) Notification')]")
    public static WebElement seventhToolTipMsg;

    @FindBy(how = How.XPATH, using = "(//span[@data-dropdown-label='Select'])[4]")
    public static WebElement roleAssigned;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Access Rights*')]")
    public static WebElement accessRights;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Allow to receive notifications for Homeowner-shared Diagnostics')]")
    public static WebElement dhrCheckbox;

    @FindBy(how = How.ID, using = "manageUserFormSave")
    public static WebElement saveButton;

    @FindBy(how = How.XPATH, using = "/html/body/div[6]/div[1]/div[2]/div[2]/div[1]/div[1]/form/div[1]/div[7]/div[2]/div/ul/li[1]")
    public static WebElement selectAccessRights;

    @FindBy(how = How.ID, using = "manageUserFormCancel")
    public static WebElement cancelButton;

    @FindBy(how = How.XPATH, using = "//*[@id='edit-user-form__email'][1]")
    public static WebElement userEmailField;

    @FindBy(how = How.XPATH, using = "//*[@data-dialog-id='dialog-body__deactivate-user']")
    public static WebElement deactivateCTA;


    @FindBy(how = How.XPATH, using = "//div[@id='cboxLoadedContent']//h1[@class='p3-account__heading-3 p3-mb-10'][normalize-space()='Deactivate User?']")
    public static WebElement deactivatePopUp;

    @FindBy(how = How.XPATH, using = "(//button[@type='button'][normalize-space()='Deactivate'])[1]")
    public static WebElement deactivateBtn;

    @FindBy(how = How.XPATH, using = "(//button[@class='p3-button__primary'][normalize-space()='Deactivate'])[1]")
    public static WebElement deactivatePopUpThruBtn;

    @FindBy(how = How.XPATH, using = "//div[@id='cboxLoadedContent']//button[@type='button'][normalize-space()='Deactivate']")
    public static WebElement deactivateConfirmBtn;

    @FindBy(how = How.XPATH, using = "/html[1]/body[1]/div[1]/main[1]/section[1]/section[3]/div[2]/div[2]/div[1]/div[1]/div[2]/div[1]/button[1]")
    public static WebElement activateBtn;

    @FindBy(how = How.XPATH, using = "//body/div[@id='colorbox']/div[@id='cboxWrapper']/div[2]/div[2]/div[1]/div[1]/div[3]/button[2]")
     public static WebElement activateConfirmBtn;

    @FindBy(how = How.XPATH, using = "//body/div[@id='colorbox']/div[@id='cboxWrapper']/div[2]/div[2]/div[1]/div[1]/form[1]/div[1]/div[3]/div[2]/button[1]")
    public static WebElement activateCTA;

    @FindBy(how = How.XPATH, using = "//body/div[@id='colorbox']/div[@id='cboxWrapper']/div[2]/div[2]/div[1]/div[3]/div[1]/h1[1]")
    public static WebElement activatePopUp;

    @FindBy(how = How.XPATH, using = "//body/div[@id='colorbox']/div[@id='cboxWrapper']/div[2]/div[2]/div[1]/div[1]/div[3]/button[2]")
    public static WebElement activatePopUpThruBtn;

}