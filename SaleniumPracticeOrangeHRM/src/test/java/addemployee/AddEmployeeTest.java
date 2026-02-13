package addemployee;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.AddEmployeePage;

public class AddEmployeeTest extends BaseTest {

    @Test
    public void addEmployeeTest() {

        // pehle login
        new LoginPage(driver).login("Admin", "admin123");

        // add employee
        String result =
            new AddEmployeePage(driver).addEmployee("ashif", "Khan");

        // verify
        Assert.assertEquals(result, "Personal Details");
    }
}
