package aseertion;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class hardaseet {
	
			
		@Test
		
		
		public void main()  throws InterruptedException{
			
			String expeted_url = "https://demowebshop.tricentis.com/";
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(1000);
			String actual_url = driver.getCurrentUrl();
			assertEquals(actual_url, expeted_url);
			System.out.println("I am in DWS");
		}
	}


