package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.AccountCreatedPage;
import pages.AccountInfoPage;
import pages.HomePage;
import pages.LoginPage;

public class LoginUserTest extends BaseTest {

	@Test
	public void verifyLoginWithCorrectEmailAndPassword() {

	    String email = "ashif" + System.currentTimeMillis() + "@gmail.com";
	    String password = "Ashif@123";

	    HomePage home = new HomePage(driver);
	    home.clickSignupLogin();

	    LoginPage login = new LoginPage(driver);
	    login.signup("Ashif", email);

	    AccountInfoPage account = new AccountInfoPage(driver);
	    account.fillAccountInfo(password);
	    account.fillAddressDetails(
	            "Ashif",
	            "Khan",
	            "ABC",
	            "Street 1",
	            "Street 2",
	            "India",
	            "MP",
	            "Bhopal",
	            "462001",
	            "9876543210"
	    );
	    account.clickCreateAccount();

	    // Continue after account created
	    AccountCreatedPage created = new AccountCreatedPage(driver);
	    created.clickContinue();

	    home.clickSignupLogin();

	    LoginPage loginPage = new LoginPage(driver);
	    loginPage.login(email, password);

	    // Now test login
	    home.clickSignupLogin();
	    login.login(email, password);

	    Assert.assertTrue(home.isLoggedInVisible());
	}
}