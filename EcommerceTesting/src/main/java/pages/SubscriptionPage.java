package pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class SubscriptionPage {

    WebDriver driver;

    public SubscriptionPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    
    @FindBy(xpath="//h2[contains(text(),'Subscription')]")
     WebElement subscriptionText;

    
    @FindBy(id="susbscribe_email")
     WebElement emailInput;

    
    @FindBy(id="subscribe")
    WebElement subscribeButton;

   
    @FindBy(xpath="//div[contains(text(),'You have been successfully subscribed!')]")
    WebElement successMessage;

    public void scrollToFooter() {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public boolean isSubscriptionTextVisible() {
        return subscriptionText.isDisplayed();
    }

    public void enterEmailAndSubscribe(String email) {
        emailInput.sendKeys(email);
        subscribeButton.click();
    }

    public boolean isSuccessMessageVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(successMessage));
        return successMessage.isDisplayed();
    }
}
