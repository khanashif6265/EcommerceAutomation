package pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class AccountCreatedPage {

    WebDriver driver;

    public AccountCreatedPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ===== ACCOUNT CREATED TEXT =====
    @FindBy(xpath="//h2[@data-qa='account-created']")
    private WebElement accountCreatedText;

    // ===== CONTINUE BUTTON =====
    @FindBy(xpath="//a[@data-qa='continue-button']")
    private WebElement continueButton;

    public boolean isAccountCreatedVisible() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(accountCreatedText));

        return accountCreatedText.isDisplayed();
    }

    public void clickContinue() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", continueButton);

        wait.until(ExpectedConditions.elementToBeClickable(continueButton));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", continueButton);
    }
}
