package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginInvalidUserTest extends BaseTest {

    @Test
    public void verifyLoginWithIncorrectEmailAndPassword() {

        HomePage home = new HomePage(driver);

        // Step 3 - Verify Home Page
        Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise"));

        // Step 4 - Click Signup/Login
        home.clickSignupLogin();

        LoginPage login = new LoginPage(driver);

        // Step 5 - Verify Login Text
        Assert.assertTrue(login.isLoginTextVisible());

        // Step 6 & 7 - Enter Wrong Credentials
        login.login("wronguser@gmail.com", "wrongpassword");

        // Step 8 - Verify Error Message
        Assert.assertTrue(login.isLoginErrorVisible(),
                "Error message not displayed!");
    }
}
