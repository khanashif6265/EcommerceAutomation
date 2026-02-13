package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.*;

public class RegisterUserTest extends BaseTest {

    @Test
    public void verifyRegisterUser() {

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

        // Step 6 & 7
        login.signup("Ashif", email);

        AccountInfoPage accountInfo = new AccountInfoPage(driver);

        // Step 8
        Assert.assertTrue(accountInfo.isEnterAccountInfoVisible());

        // Step 9,10,11
        accountInfo.fillAccountInfo(password);

        // Step 12
        accountInfo.fillAddressDetails(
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

        // Step 13
        accountInfo.clickCreateAccount();

        AccountCreatedPage created = new AccountCreatedPage(driver);

        // Step 14
        Assert.assertTrue(created.isAccountCreatedVisible());

        // Step 15
        created.clickContinue();

        // Step 16
        Assert.assertTrue(home.isLoggedInVisible());

        // Step 17
        home.clickDeleteAccount();

        DeleteAccountPage delete = new DeleteAccountPage(driver);

        // Step 18
        Assert.assertTrue(delete.isAccountDeletedVisible());
        delete.clickContinue();
    }
}