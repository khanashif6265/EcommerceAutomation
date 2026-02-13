package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {
	WebDriver driver;
	public ProductsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//h2[contains(text(),'All Products')]")
    private WebElement allProductsText;
	
	@FindBy(xpath="//div[@class='features_items']")
    private WebElement productsList;

	
	 @FindBy(xpath="(//a[contains(text(),'View Product')])[1]")
	    private WebElement firstViewProduct;
	 
	 @FindBy(xpath="//input[@id='search_product']")
	 private WebElement searchInput;

	 @FindBy(xpath="//button[@id='submit_search']")
	 private WebElement searchButton;

	 @FindBy(xpath="//h2[contains(text(),'Searched Products')]")
	 private WebElement searchedProductsText;

	 @FindBy(xpath="//div[@class='productinfo text-center']/p")
	 private java.util.List<WebElement> searchedProductsList;

	 public void searchProduct(String productName) {
		    searchInput.sendKeys(productName);
		    searchButton.click();
		}

	 public boolean isSearchedProductsVisible() {
		    return searchedProductsText.isDisplayed();
		}

	 public boolean areSearchResultsRelated(String productName) {

		    for (WebElement product : searchedProductsList) {
		        if (!product.getText().toLowerCase().contains(productName.toLowerCase())) {
		            return false;
		        }
		    }
		    return true;
		}

	 
	 public boolean isAllProductsPageVisible() {
	        return allProductsText.isDisplayed();
	    }
	 public boolean isProductsListVisible() {
	        return productsList.isDisplayed();
	    }
	 public void clickFirstViewProduct() {
	        firstViewProduct.click();
	    }
}
