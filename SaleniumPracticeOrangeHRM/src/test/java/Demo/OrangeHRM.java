package Demo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OrangeHRM {
public WebDriver driver;
	
@BeforeTest
	public void setup() {
		System.out.println("Before Test executed");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

@Test(priority=1)
public void doLoginWihtInvalidCredential() throws InterruptedException {
//find username
	driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	// find password
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("123");
	// login button click
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	String message_expected = "Invalid credentials";
	String message_actual = driver.findElement(By.xpath("//div[@role='alert']")).getText();
	Assert.assertTrue(message_actual.contains(message_actual));
	Thread.sleep(1500);
}

@Test(priority=2)
public void loginTestWithValidCredential() {
	//find username
	driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	// find password
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
	// login button click
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	//verify if the login was successful by checking the page title or a specific element
	String pageTitle = driver.getTitle();
	/*if(pageTitle.equals("OrangeHRM")) {
		System.out.println("Login successfull!");
	}else {
		System.out.println("Login failed");
	}*/
	
	
	Assert.assertEquals("OrangeHRM", pageTitle);
}

@Test(priority=3)
public void addEmployee() throws InterruptedException 
{
	login();
	driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();
	driver.findElement(By.xpath("//a[normalize-space()='Add Employee']")).click();
	driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("ashif");
	driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Khan");
	//driver.findElement(By.xpath("//input[@class='oxd-input oxd-input--focus']")).click();
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	

	// Verify if the employe  is successfully added by checking the employee list personal details
	String confirmationMessage = driver.findElement(By.xpath("//h6[normalize-space()='Personal Details']")).getText();
	
//	if(confirmationMessage.contains("Personal Details")) {
//		System.out.println("Employee added successfully");
//	}else {
//		System.out.println("Failed to add employee!");
//	}
	logOut();
	Assert.assertEquals("Personal Details", confirmationMessage);

}

@Test(priority=4)
public void searchEmployeeName() {
	login();
	driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active']")).click();
	driver.findElement(By.xpath("//a[normalize-space()='Employee List']")).click();
	driver.findElement(By.xpath("//div[@class='oxd-autocomplete-text-input oxd-autocomplete-text-input--focus']//input[@placeholder='Type for hints...']")).sendKeys("ashif");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	List<WebElement> element = driver.findElements(By.xpath("//span[normalize-space()='(5) Records Found']"));
	for(int i=0;i<element.size();i++) {
		System.out.println("At index " +i+"text is :" + element.get(i).getText());
		
	}
	//driver.findElement(By.xpath(""))
}


     public void login() {
	  driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		// find password
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Admin123");
		// login button click
		driver.findElement(By.xpath("//button[@type='submit']")).click();
  }

   public void logOut()  {
	driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
	driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
	
}
@AfterTest
public void tearDown() throws InterruptedException
{
	//logOut();
	driver.close();
	driver.quit(); 
}
}