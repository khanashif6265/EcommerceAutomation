package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailPage {
	WebDriver driver;
	public ProductDetailPage(WebDriver driver) {
		this.driver=driver;
	    PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//div[@class='product-information']/h2")
    private WebElement productName;
	
	@FindBy(xpath="//p[contains(text(),'Category')]")
    private WebElement category;
	
	@FindBy(xpath="//span[contains(text(),'Rs.')]")
    private WebElement price;

	@FindBy(xpath="//b[contains(text(),'Availability')]")
    private WebElement availability;
	
	@FindBy(xpath="//b[contains(text(),'Condition')]")
    private WebElement condition;
	
	@FindBy(xpath="//b[contains(text(),'Brand')]")
    private WebElement brand;
	
	public boolean isProductDetailVisible() {
		return productName.isDisplayed()
				&& category.isDisplayed()
				&& price.isDisplayed()
				&& availability.isDisplayed()
				&& condition.isDisplayed()
				&& brand.isDisplayed();
	}
}
