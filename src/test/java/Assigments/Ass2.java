package Assigments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ass2 {
	
	
	
	
	 public static  void main(String [] args)  throws InterruptedException{
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://demowebshop.tricentis.com");
		 
		 
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys("jawlekarsayali@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("Sayali");
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	
	Thread.sleep(1000);
	 driver.findElement(By.id("pollanswers-1")) .click();
	 Thread.sleep(1000);
	 
	 driver.findElement(By.id("pollanswers-2")).click();
	 Thread.sleep(1000);
	 

	 driver.findElement(By.id("pollanswers-3")).click();
	 
	 Thread.sleep(1000);
	 

	 driver.findElement(By.id("pollanswers-4")).click();
	 Thread.sleep(1000);

	 driver.close();

	 
	

	
	
	
	

}
}
