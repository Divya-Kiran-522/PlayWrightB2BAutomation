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

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[1]/div[1]/div[1]/span")
    public static WebElement verifyTitleMU;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[1]/div[1]/div[2]")
    public static WebElement verifyNoOfrecords;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[1]/div[2]/div[1]/div[3]/span")
    public static WebElement verifyNoOfrecordsDisplayingPerPage;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[1]/div[2]/div[2]/div/span[1]")
    public static WebElement verifyActiveTab;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[1]/div[2]/div[2]/div/span[2]")
    public static WebElement verifyInactiveTab;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[2]/div[1]")
    public static WebElement totalRecords;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[1]/div[2]/div[1]")
    public static WebElement elementLocation;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[1]/div[1]/div[2]")
    public static WebElement verifyNumberOfrecords;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[2]/div[2]/div/div[1]/div[4]/div[1]/div[1]/p[2]")
    public static WebElement loggedInUserAccNo;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[2]/div[1]/div[1]/div[2]/img")
    public static WebElement firstThreeDot;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Edit')]")
    public static WebElement editButton;

    @FindBy(how = How.XPATH, using = "//*[@data-id-key='manageUserForm_account']")
    public static WebElement registeredAccountDetails;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[1]/div[3]/div[2]/div/div[1]/span")
    public static WebElement firstColumnName;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[1]/div[3]/div[2]/div/div[2]/span")
    public static WebElement secondColumnName;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[1]/div[3]/div[2]/div/div[3]/span")
    public static WebElement thirdColumnName;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[1]/div[3]/div[2]/div/div[4]/span")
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

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[1]")
    public static WebElement userRoleFilter;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]")
    public static WebElement accessRightsFilter;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]")
    public static WebElement featuresEnabledFilter;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[1]/div[2]/lablel")
    public static WebElement companyAdministratorFilterValue;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[1]/div[3]/lablel")
    public static WebElement companyEmployeeFilterValue;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[2]/lablel")
    public static WebElement fullAccessFiltervalue;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[2]/lablel")
    public static WebElement NoOrderingWithLimitedPricingFilterValue;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[4]/lablel")
    public static WebElement NoOrderingOrPricingFilterValue;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[5]/lablel")
    public static WebElement NoOrderingWithPricingFilterValue;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[3]/div[2]/lablel")
    public static WebElement homeownersharedDiagnosticsDHRNotificationFilterValue;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[1]/div[2]/input")
    public static WebElement companyAdministratorCheckbox;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[1]/div[3]/input")
    public static WebElement companyEmployeeCheckbox;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[2]/input")
    public static WebElement fullAccessCheckbox;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[3]/input")
    public static WebElement noOrderingWithLimitedPricingCheckbox;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[3]/input")
    public static WebElement noOrderingOrPricingCheckbox;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[5]/input")
    public static WebElement noOrderingWithPricingCheckbox;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[3]/div[2]/lablel")
    public static WebElement homeownersharedDiagnosticsDHRNotificationCheckbox;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[1]/div[2]/div")
    public static WebElement firstToolTip;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[1]/div[2]/div/div")
    public static WebElement firstToolTipMsg;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[1]/div[3]/div/img")
    public static WebElement secondToolTip;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[1]/div[3]/div/div")
    public static WebElement secondToolTipMsg;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[2]/div/img")
    public static WebElement thirdToolTip;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[2]/div/div")
    public static WebElement thirdToolTipMsg;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[3]/div/img")
    public static WebElement fourthToolTip;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[3]/div/div")
    public static WebElement fourthToolTipMsg;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[4]/div/img")
    public static WebElement fifthToolTip;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[4]/div/div")
    public static WebElement fifthToolTipMsg;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[5]/div/img")
    public static WebElement sixthToolTip;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[2]/div[5]/div/div")
    public static WebElement sixthToolTipMsg;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[3]/div[2]/div/img")
    public static WebElement seventhToolTip;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[1]/div[3]/div[2]/div/div")
    public static WebElement seventhToolTipMsg;

    @FindBy(how = How.XPATH, using = "/html/body/div[7]/div[1]/div[2]/div[2]/div[1]/div[1]/form/div[1]/div[6]/div[2]/div")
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

    @FindBy(how = How.XPATH, using = "/html/body/div[7]/div[1]/div[2]/div[2]/div[1]/div[2]")
    public static WebElement deactivatePopUp;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[2]/div[1]/div[1]/div[2]/div/button")
    public static WebElement deactivateBtn;

    @FindBy(how = How.XPATH, using = "/html/body/div[7]/div[1]/div[2]/div[2]/div[1]")
    public static WebElement deactivatePopUpThruBtn;

    @FindBy(how = How.XPATH, using = "/html/body/div[7]/div[1]/div[2]/div[2]/div[1]/div/div[3]/button[2]")
    public static WebElement deactivateConfirmBtn;

    @FindBy(how = How.XPATH, using = "/html/body/div[2]/main/section/section[3]/div[2]/div[2]/div[1]/div/div[2]/div/button")
    public static WebElement activateBtn;

    @FindBy(how = How.XPATH, using = "/html/body/div[7]/div[1]/div[2]/div[2]/div[1]/div/div[3]/button[2]")
     public static WebElement activateConfirmBtn;

    @FindBy(how = How.XPATH, using = "/html/body/div[7]/div[1]/div[2]/div[2]/div[1]/div[1]/form/div[1]/div[3]/div[2]/button")
    public static WebElement activateCTA;

    @FindBy(how = How.XPATH, using = "/html/body/div[7]/div[1]/div[2]/div[2]/div[1]/div[3]")
    public static WebElement activatePopUp;

    @FindBy(how = How.XPATH, using = "//div[@id='cboxLoadedContent']//div[@id='dialog-body__activate-user-m']")
    public static WebElement activatePopUpThruBtn;

}