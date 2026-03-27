package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class Parameterization {
	
	
	public static WebDriver driver;
	
	@Parameters
		@Test
	
	public void main1(String browser) throws InterruptedException{
		
		if(browser.equalsIgnoreCase(browser)) {
			
			driver = new ChromeDriver();
		}
		else if( browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();

		}
		
		else if( browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();

		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id(browser));
		
		
		
		
		
		}}
		


