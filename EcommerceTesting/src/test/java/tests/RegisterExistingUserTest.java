package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.*;

public class RegisterExistingUserTest extends BaseTest {

    @Test
    public void verifyRegisterUserWithExistingEmail() {

        String email = "ashif" + System.currentTimeMillis() + "@gmail.com";
        String password = "Ashif@123";

        HomePage home = new HomePage(driver);

        // Step 3
        Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise"));

        // Step 4
        home.clickSignupLogin();

        LoginPage login = new LoginPage(driver);

        // Step 5
        Assert.assertTrue(login.isNewUserSignupVisible());

        // Step 6 & 7 - First registration
        login.signup("Ashif", email);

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

        // Logout
        home.clickLogout();

        // Step 6 Again - Try same email
        home.clickSignupLogin();
        login.signup("Ashif", email);

        // Step 8 - Verify error
        Assert.assertTrue(login.isEmailAlreadyExistErrorVisible(),
                "Email already exist error not displayed!");
    }
}
