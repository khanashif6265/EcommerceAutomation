package SearchEmployee;


import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import pages.SearchEmployeePage;

public class SearchEmployeeTest extends BaseTest {

    @Test
    public void searchEmployeeTest() {
    	new LoginPage(driver).login("Admin", "admin123");
    	new SearchEmployeePage(driver).searchEmployee("ashif");


        List<WebElement> results =
            new SearchEmployeePage(driver).searchEmployee("ashif");

        for (int i = 0; i < results.size(); i++) {
            System.out.println("At index " + i + " text is : " + results.get(i).getText());
        }
    }
}
