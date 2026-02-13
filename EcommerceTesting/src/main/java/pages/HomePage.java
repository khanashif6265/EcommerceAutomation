package pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//a[contains(text(),'Signup / Login')]")
    private WebElement signupLoginBtn;

    @FindBy(xpath="//a[contains(text(),'Delete Account')]")
    private WebElement deleteAccountBtn;

    @FindBy(xpath="//a[contains(text(),'Logged in as')]")
    private WebElement loggedInText;

    @FindBy(xpath="//a[contains(text(),'Logout')]")
    private WebElement logoutBtn;
    
    @FindBy(xpath="//a[normalize-space()='Contact us']")
    private WebElement contactUsBtn;
    
    @FindBy(xpath="//a[normalize-space()='Test Cases']")
    private WebElement testCasesBtn;
    
    @FindBy(xpath="//a[@href='/products']")
    private WebElement productsBtn;
    
    public void clickProducts() {
    	productsBtn.click();
    }
    
    public void clickTestCase() {
    	testCasesBtn.click();
    }
    
    public void clickContactUs() {
        contactUsBtn.click();
    }

    public void clickSignupLogin() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By signupLocator = By.xpath("//a[contains(text(),'Signup / Login')]");

        wait.until(ExpectedConditions.visibilityOfElementLocated(signupLocator));

        driver.findElement(signupLocator).click();
    }


    public boolean isLoggedInVisible() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(loggedInText));

        return loggedInText.isDisplayed();
    }


    public void clickLogout() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(logoutBtn));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", logoutBtn);
    }

    public void clickDeleteAccount() {
        deleteAccountBtn.click();
    }
}
