package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.ProductsPage;

public class SearchProductTest extends BaseTest {
	
	@Test
	public void verifySearchProduct() {
		HomePage home = new HomePage(driver);
		
		Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise"));
		home.clickProducts();
		
		ProductsPage products = new ProductsPage(driver);
		products.searchProduct("Blue Top");
		
		Assert.assertTrue(products.isSearchedProductsVisible());
		Assert.assertTrue(products.areSearchResultsRelated("Blue Top"));
	}

}
