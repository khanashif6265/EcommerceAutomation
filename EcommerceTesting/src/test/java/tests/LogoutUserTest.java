package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.AccountCreatedPage;
import pages.AccountInfoPage;
import pages.HomePage;
import pages.LoginPage;

public class LogoutUserTest extends BaseTest {

	@Test
	public void verifyLogoutUser() {

	    String email = "ashif" + System.currentTimeMillis() + "@gmail.com";
	    String password = "Ashif@123";

	    HomePage home = new HomePage(driver);

	    // Step 1: Go to Signup/Login
	    home.clickSignupLogin();

	    LoginPage login = new LoginPage(driver);
	    login.signup("Ashif", email);

	    // Step 2: Complete registration
	    AccountInfoPage account = new AccountInfoPage(driver);
	    account.fillAccountInfo(password);
	    account.fillAddressDetails(
	            "Ashif", "Khan", "ABC",
	            "Street1", "Street2",
	            "India", "MP", "Bhopal",
	            "462001", "9876543210"
	    );
	    account.clickCreateAccount();

	    AccountCreatedPage created = new AccountCreatedPage(driver);
	    created.clickContinue();

	    // Step 3: Verify login success
	    Assert.assertTrue(home.isLoggedInVisible());

	    // Step 4: Logout
	    home.clickLogout();

	    // Step 5: Verify redirected to login page
	    Assert.assertTrue(driver.getCurrentUrl().contains("login"));
	}
}