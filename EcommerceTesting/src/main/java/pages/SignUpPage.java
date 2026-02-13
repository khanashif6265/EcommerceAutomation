package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignUpPage {

    WebDriver driver;

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@placeholder='Name']")
    private WebElement name;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    private WebElement emailAddress;

    @FindBy(xpath = "//button[@data-qa='signup-button']")
    private WebElement signupBtn;

    // ===== ACTION METHODS =====

    public void enterName(String userName) {
        name.sendKeys(userName);
    }

    public void enterEmail(String email) {
        emailAddress.sendKeys(email);
    }

    public void clickSignup() {
        signupBtn.click();
    }
}
