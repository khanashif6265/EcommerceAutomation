package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.*;

public class TestCasesTest extends BaseTest{
	
	@Test
    public void verifyTestCasesPage() {

        HomePage home = new HomePage(driver);

        // Step 3
        Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise"));

        // Step 4
        home.clickTestCase();

        TestCasesPage testCases = new TestCasesPage(driver);

        // Step 5
        Assert.assertTrue(testCases.isTestCasesPageVisible());
    }
}
