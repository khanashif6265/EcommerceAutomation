package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchEmployeePage {

    WebDriver driver;

    public SearchEmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    By pimMenu = By.xpath("//span[normalize-space()='PIM']");
    By employeeList = By.xpath("//a[normalize-space()='Employee List']");
    By searchInput = By.xpath("//input[@placeholder='Type for hints...']");
    By searchBtn = By.xpath("//button[@type='submit']");
    By recordFound = By.xpath("//span[contains(text(),'Records Found')]");

    public List<WebElement> searchEmployee(String name) {

        // 🔴 STEP 1: PIM click
        driver.findElement(pimMenu).click();

        // 🔴 STEP 2: Employee List click
        driver.findElement(employeeList).click();

        // 🔴 STEP 3: Search
        driver.findElement(searchInput).sendKeys(name);
        driver.findElement(searchBtn).click();

        return driver.findElements(recordFound);
    }
}
