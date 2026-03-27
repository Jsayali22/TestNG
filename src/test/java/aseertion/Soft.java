package aseertion;

import static org.testng.Assert.assertFalse;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft {

   public static WebDriver driver = null;
	 
	 @Test
	 public void main() throws InterruptedException {
		 
		 SoftAssert  softA = new SoftAssert();
		 softA. assertNull(driver,"It doesnt contains null");
		 System.out.println("It contains null");
		 
		 
		 String expected_url="https://demowebshop.tricentis.com/";
	         driver=new ChromeDriver();
	         softA. assertNotNull(driver,"contains null");
	         System.out.println();
	         
	         driver.manage().window().maximize();
	         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	         driver.get("https://demowebshop.tricentis.com/");
			driver.findElement(By.className("ico-login")).click();
			driver.findElement(By.id("Email")).sendKeys("harshadkadam9699@gmail.com");
			driver.findElement(By.name("Password")).sendKeys("Harsh@123");
			driver.findElement(By.cssSelector(".button-1.login-button")).click();
			Thread.sleep(3000);
			
			String actual_url=driver.getCurrentUrl();
			//1)Assert equals method here
			softA.assertEquals(actual_url, expected_url);
			 System.out.println("I am in DWS ");
			WebElement Excellent = driver.findElement(By.id("pollanswers-1"));
			//3)Assert True method here
			Excellent.click();
			softA.assertTrue(Excellent.isSelected(),"Excellent radio button is not selected");
			softA.assertFalse(Excellent.isSelected(),"Excellent radio button is selected");
			System.out.println("Excellent radio button is not selected");
	        driver.close();
	}

	}
	
	
	
	

	
	
	




