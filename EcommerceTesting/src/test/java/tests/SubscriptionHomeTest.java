package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.SubscriptionPage;

public class SubscriptionHomeTest extends BaseTest {

    @Test
    public void verifySubscriptionInHomePage() {

        
        Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise"));

        SubscriptionPage subscription = new SubscriptionPage(driver);

        
        subscription.scrollToFooter();

        
        Assert.assertTrue(subscription.isSubscriptionTextVisible());

        
        subscription.enterEmailAndSubscribe(
                "ashif" + System.currentTimeMillis() + "@gmail.com"
        );

        
        Assert.assertTrue(subscription.isSuccessMessageVisible());
    }
}
