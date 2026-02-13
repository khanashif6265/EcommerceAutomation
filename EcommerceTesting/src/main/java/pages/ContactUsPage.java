package pages;

import java.io.File;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class ContactUsPage {

    WebDriver driver;

    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//h2[contains(text(),'Get In Touch')]")
    private WebElement getInTouchText;

    @FindBy(xpath="//input[@name='name']")
    private WebElement nameField;

    @FindBy(xpath="//input[@name='email']")
    private WebElement emailField;

    @FindBy(xpath="//input[@name='subject']")
    private WebElement subjectField;

    @FindBy(xpath="//textarea[@name='message']")
    private WebElement messageField;

    @FindBy(xpath="//input[@name='upload_file']")
    private WebElement uploadFile;

    @FindBy(xpath="//input[@name='submit']")
    private WebElement submitButton;

    @FindBy(xpath="//div[contains(text(),'Success! Your details have been submitted successfully.')]")
    private WebElement successMessage;

    @FindBy(xpath="//span[contains(text(),'Home')]")
    private WebElement homeButton;

    public boolean isGetInTouchVisible() {
        return getInTouchText.isDisplayed();
    }

    public void fillContactForm(String name, String email, String subject, String message) {
        nameField.sendKeys(name);
        emailField.sendKeys(email);
        subjectField.sendKeys(subject);
        messageField.sendKeys(message);
    }

    public void uploadFile() {

        uploadFile.sendKeys("C:\\Users\\khana\\Music\\infosys.pdf");
        System.out.println(new File("src/test/resources/infosys.pdf").getAbsolutePath());

    }



    public void clickSubmit() {
        submitButton.click();
    }

    public void acceptAlert() {
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    public boolean isSuccessMessageVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(successMessage));
        return successMessage.isDisplayed();
    }

    public void clickHome() {
        homeButton.click();
    }
}
