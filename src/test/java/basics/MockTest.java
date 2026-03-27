package basics;




import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class MockTest {

	
	
	
	
	
		public class OrangeHRMDemo {
	    ChromeDriver driver = new ChromeDriver();
	  
	 
	 public void preCondition() {
	  
	   driver.manage().window().maximize();
	   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	 }
	 
	 public void close() throws InterruptedException {
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	   Thread.sleep(2000);
	     driver.quit();
	 }
	 
	 public void login()  {
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  driver.findElement(By.xpath("//div//input[@placeholder='Username']")).sendKeys("Admin");
	  driver.findElement(By.xpath("//div//input[@placeholder='Password']")).sendKeys("admin123");
	  driver.findElement(By.xpath("//button[@type='submit']")).click();
	 }
	 @BeforeSuite
	 public void assignLeave() throws InterruptedException {
	   preCondition();
	   Thread.sleep(2000);
	   login();
	   Thread.sleep(1000);
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  WebElement assignLeave = driver.findElement(By.xpath("//button[@title='Assign Leave']"));
	  System.out.println("Assign Leave : "+assignLeave.isEnabled());
	  close();
	 }
	 @BeforeTest
	 
	 public void leaveList() throws InterruptedException{
	   preCondition();
	   Thread.sleep(2000);
	   login();
	   Thread.sleep(1000);
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  WebElement leaveList = driver.findElement(By.xpath("//button[@title='Leave List']"));
	  System.out.println("LEAVE LIST :"+leaveList.isEnabled());
	  close();
	 }
	 @BeforeClass
	 public void timeSheets() throws InterruptedException  {
	   preCondition();
	   Thread.sleep(2000);
	   login();
	   Thread.sleep(1000);
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  WebElement timeSheets=driver.findElement(By.xpath("//button[@title='Timesheets']"));
	  System.out.println("TIME SHEETS"+timeSheets.isEnabled());
	  close();
	 }
	 @BeforeMethod
	 public void applyLeave() throws InterruptedException {
	   preCondition();
	   Thread.sleep(2000);
	   login();
	   Thread.sleep(1000);
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 WebElement applyLeave = driver.findElement(By.xpath("//button[@title='Apply Leave']"));
	  System.out.println("APPLY LEAVE"+applyLeave.isEnabled());
	  close();
	 }
	 @Test
	 public void myLeave() throws InterruptedException {
	   preCondition();
	   Thread.sleep(2000);
	   login();
	   Thread.sleep(1000);
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  WebElement myLeave = driver.findElement(By.xpath("//button[@title='My Leave']"));
	  System.out.println("MY LEAVE"+myLeave.isEnabled());
	  close();
	 }
	 @AfterMethod
	 public void myTimeSheets() throws InterruptedException  {
	   preCondition();
	   Thread.sleep(2000);
	   login();
	   Thread.sleep(1000);
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  WebElement myTimeSheets = driver.findElement(By.xpath("//button[@title='My Timesheet']"));
	  System.out.println("MY TIME SHEETS"+myTimeSheets.isEnabled());
	  close();
	 }
	 }
}
