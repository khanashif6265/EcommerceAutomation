package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AccountInfoPage {

    WebDriver driver;

    public AccountInfoPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ENTER ACCOUNT INFORMATION TEXT
    @FindBy(xpath = "//b[contains(text(),'Enter Account Information')]")
    private WebElement enterAccountInfoText;

    @FindBy(id = "id_gender1")
    private WebElement titleMr;

    @FindBy(id = "password")
    private WebElement password;

    @FindBy(id = "days")
    private WebElement day;

    @FindBy(id = "months")
    private WebElement month;

    @FindBy(id = "years")
    private WebElement year;

    @FindBy(id = "newsletter")
    private WebElement newsletter;

    @FindBy(id = "optin")
    private WebElement offers;

    @FindBy(xpath = "//button[@data-qa='create-account']")
    private WebElement createAccountBtn;

    // ADDRESS FIELDS
    @FindBy(id="first_name")
    private WebElement firstName;

    @FindBy(id="last_name")
    private WebElement lastName;

    @FindBy(id="company")
    private WebElement company;

    @FindBy(id="address1")
    private WebElement address1;

    @FindBy(id="address2")
    private WebElement address2;

    @FindBy(id="country")
    private WebElement country;

    @FindBy(id="state")
    private WebElement state;

    @FindBy(id="city")
    private WebElement city;

    @FindBy(id="zipcode")
    private WebElement zipcode;

    @FindBy(id="mobile_number")
    private WebElement mobileNumber;

    // ================= METHODS =================

    public boolean isEnterAccountInfoVisible() {
        return enterAccountInfoText.isDisplayed();
    }

    public void fillAccountInfo(String pass) {

        titleMr.click();
        password.sendKeys(pass);

        new Select(day).selectByVisibleText("10");
        new Select(month).selectByVisibleText("May");
        new Select(year).selectByVisibleText("1998");

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", newsletter);
        js.executeScript("arguments[0].click();", newsletter);

        js.executeScript("arguments[0].scrollIntoView(true);", offers);
        js.executeScript("arguments[0].click();", offers);
    }


    public void fillAddressDetails(String fName, String lName, String comp,
                                   String addr1, String addr2,
                                   String countryName,
                                   String st, String ct,
                                   String zip, String mobile) {

        firstName.sendKeys(fName);
        lastName.sendKeys(lName);
        company.sendKeys(comp);
        address1.sendKeys(addr1);
        address2.sendKeys(addr2);

        new Select(country).selectByVisibleText(countryName);

        state.sendKeys(st);
        city.sendKeys(ct);
        zipcode.sendKeys(zip);
        mobileNumber.sendKeys(mobile);
    }

    public void clickCreateAccount() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", createAccountBtn);
        js.executeScript("arguments[0].click();", createAccountBtn);
    }

}
