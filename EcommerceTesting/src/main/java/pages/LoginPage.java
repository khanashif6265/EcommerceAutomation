package pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ===== Login Section =====

    @FindBy(xpath="//h2[contains(text(),'Login to your account')]")
    private WebElement loginText;

    @FindBy(xpath="//input[@data-qa='login-email']")
    private WebElement loginEmail;

    @FindBy(xpath="//input[@data-qa='login-password']")
    private WebElement loginPassword;

    @FindBy(xpath="//button[@data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(xpath="//p[contains(text(),'Your email or password is incorrect!')]")
    private WebElement loginErrorMessage;
    
 // ===== New User Signup Section =====

    @FindBy(xpath="//h2[contains(text(),'New User Signup!')]")
    private WebElement newUserSignupText;

    @FindBy(xpath="//input[@data-qa='signup-name']")
    private WebElement signupName;

    @FindBy(xpath="//input[@data-qa='signup-email']")
    private WebElement signupEmail;

    @FindBy(xpath="//button[@data-qa='signup-button']")
    private WebElement signupButton;
    
    @FindBy(xpath="//p[contains(text(),'Email Address already exist!')]")
    private WebElement emailAlreadyExistError;

    public boolean isEmailAlreadyExistErrorVisible() {
        return emailAlreadyExistError.isDisplayed();
    }
    
    public boolean isNewUserSignupVisible() {
        return newUserSignupText.isDisplayed();
    }

    public void signup(String name, String email) {
        signupName.clear();
        signupName.sendKeys(name);
        signupEmail.clear();
        signupEmail.sendKeys(email);
        signupButton.click();
    }


    public boolean isLoginTextVisible() {
        return loginText.isDisplayed();
    }

    public void login(String email, String password) {
        loginEmail.clear();
        loginPassword.clear();
        loginEmail.sendKeys(email);
        loginPassword.sendKeys(password);
        loginButton.click();
    }

    public boolean isLoginErrorVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(loginErrorMessage));
        return loginErrorMessage.isDisplayed();
    }
}
