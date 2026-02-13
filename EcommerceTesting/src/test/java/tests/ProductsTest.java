package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.ProductDetailPage;
import pages.ProductsPage;

public class ProductsTest extends BaseTest {

	@Test
	public void verifyAllProductsAndProductDetails() {
		HomePage home = new HomePage(driver);
		
		Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise"));
		
		home.clickProducts();
		
		ProductsPage products = new ProductsPage(driver);
		
		Assert.assertTrue(products.isAllProductsPageVisible());
		
		Assert.assertTrue(products.isProductsListVisible());
		
		products.clickFirstViewProduct();
		
		ProductDetailPage detail = new ProductDetailPage(driver);
		
		Assert.assertTrue(detail.isProductDetailVisible());
	}
	
}
