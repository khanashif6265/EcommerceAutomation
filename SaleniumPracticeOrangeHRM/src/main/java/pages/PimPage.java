package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPage {

    WebDriver driver;

    public PimPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//a[normalize-space()='Add Employee']")
    WebElement addEmployee;

    @FindBy(xpath="//input[@placeholder='First Name']")
    WebElement firstName;

    @FindBy(xpath="//input[@placeholder='Last Name']")
    WebElement lastName;

    @FindBy(xpath="//button[@type='submit']")
    WebElement saveBtn;

    @FindBy(xpath="//h6[normalize-space()='Personal Details']")
    WebElement personalDetails;

    public void addEmployee(String fn, String ln) {
        addEmployee.click();
        firstName.sendKeys(fn);
        lastName.sendKeys(ln);
        saveBtn.click();
    }

    public boolean isEmployeeAdded() {
        return personalDetails.isDisplayed();
    }
}
