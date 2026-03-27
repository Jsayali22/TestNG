package listeners;

import static org.testng.Assert.fail;

//import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.crm.listners.Sample.class)     // for connection between sample class and  DashboardListners cla

public class DashboardListners {
	
	
	 
	@Test(priority = 0)
	public void main1() {
		// for success
		WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.chennaisuperkings.com/");
    System.out.println("From  @ test main1");
		

		
		
	
	
	
	// for fail
//	WebDriver driver = new ChromeDriver();
//	driver.manage().window().maximize();
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//	driver.get("https://www.chennaisuperkings.com/");
//	System.out.println("From  @ test main");
//	fail();

}
	@Test(priority = 1)
	public void main2() {
		// for success
		WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.mumbaiindians.com/");
    System.out.println("From  @ test main2");
    fail();
	
	
	
}
	
	 @Test  (priority = 2,dependsOnMethods = "main2")
	public void main3() {
		// for success
		WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.royalchallengers.com/");
    System.out.println("From  @ test main3");
    
	

	
	
	
	
	
	}
	
	
}
