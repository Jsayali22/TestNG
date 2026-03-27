package utility;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	
	
	
	
	
	
	
	
	

	public static ChromeDriver driver = null;
	public static void preCondition() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		//Thread.sleep(100);
		driver.get("https://demowebshop.tricentis.com/");
		
		
	}
	
	public static void login() {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("Sayali@gmail.com");
		driver.findElement(By.id("Passward")).sendKeys("Sayali@23");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		
		
	}
	
	public  static void logout() {
		driver.findElement(By.linkText("logout")).click();
		
	}
	public static void postCondition() {
		driver.close();
	}
	
	
		

}






