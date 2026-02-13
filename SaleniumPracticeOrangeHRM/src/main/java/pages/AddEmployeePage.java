package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddEmployeePage {

    WebDriver driver;

    public AddEmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    By pimMenu = By.xpath("//span[normalize-space()='PIM']");
    By addEmployee = By.xpath("//a[normalize-space()='Add Employee']");
    By firstName = By.xpath("//input[@placeholder='First Name']");
    By lastName = By.xpath("//input[@placeholder='Last Name']");
    By saveBtn = By.xpath("//button[@type='submit']");
    By personalDetails = By.xpath("//h6[normalize-space()='Personal Details']");

    public String addEmployee(String fname, String lname) {

        driver.findElement(pimMenu).click();
        driver.findElement(addEmployee).click();

        driver.findElement(firstName).sendKeys(fname);
        driver.findElement(lastName).sendKeys(lname);

        // loader ke liye simple wait
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.findElement(saveBtn).click();

        return driver.findElement(personalDetails).getText();
    }
}
