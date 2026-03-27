package com.crm.BaseClass;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class  DwstestNG{
	static ChromeDriver driver = new ChromeDriver();
	

	public static void preCondition() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	}
	

	public  static void login() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.xpath("//div//li[2]")).click();
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("sayali@gmail.com");
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("Sayali@123");
		driver.findElement(By.xpath("//div//input[@value='Log in']")).click();
	}
	
	public static void logout() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.xpath("//div//ul//li[2]//a[contains(text(),'Log out')]")).click();
		
	}

	public  static void postCondition() {
		driver.close();
	}
}