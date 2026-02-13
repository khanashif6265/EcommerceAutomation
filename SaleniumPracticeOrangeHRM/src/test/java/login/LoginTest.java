package login;




import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void invalidLoginTest() {
        LoginPage lp = new LoginPage(driver);
        lp.login("Admin", "123");
        Assert.assertTrue(lp.getErrorMessage().contains("Invalid credentials"));
    }

    @Test
    public void validLoginTest() {
        LoginPage lp = new LoginPage(driver);
        lp.login("Admin", "admin123");
        Assert.assertEquals(driver.getTitle(), "OrangeHRM");
    }
}
