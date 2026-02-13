package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.*;

public class ContactUsTest extends BaseTest {

    @Test
    public void verifyContactUsForm() {

        HomePage home = new HomePage(driver);

        // Step 3
        Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise"));

        // Step 4
        home.clickContactUs();

        ContactUsPage contact = new ContactUsPage(driver);

        // Step 5
        Assert.assertTrue(contact.isGetInTouchVisible());

        // Step 6
        contact.fillContactForm(
                "Ashif",
                "ashif@gmail.com",
                "Test Subject",
                "This is automation test message"
        );

        // Step 7 - File upload
        contact.uploadFile();

        // Step 8
        contact.clickSubmit();

        // Step 9 - Accept Alert
        contact.acceptAlert();

        // Step 10
        Assert.assertTrue(contact.isSuccessMessageVisible());

        // Step 11
        contact.clickHome();
        Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise"));
    }
}
