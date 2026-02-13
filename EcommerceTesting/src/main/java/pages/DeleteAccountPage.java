package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DeleteAccountPage {

	 WebDriver driver;

	    public DeleteAccountPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    @FindBy(xpath="//b[text()='Account Deleted!']")
	    private WebElement accountDeletedText;

	    @FindBy(xpath="//a[@data-qa='continue-button']")
	    private WebElement continueBtn;

	    public boolean isAccountDeletedVisible() {
	        return accountDeletedText.isDisplayed();
	    }

	    public void clickContinue() {
	        continueBtn.click();
	    }


}
