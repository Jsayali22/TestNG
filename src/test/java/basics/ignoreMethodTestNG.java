package basics;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class ignoreMethodTestNG {
	
	
	
	    @Test(priority = 1)
	    public void rcb() {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

	        driver.get("https://www.royalchallengers.com/");
	        driver.close();
	    }

	    @Test(priority = 2,enabled = true)
	    public void csk() {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

	        driver.get("https://www.chennaisuperkings.com/");
	        driver.close();
	    }

	    @Test(priority = 3,enabled = false)
	    public void mi() {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

	        driver.get("https://www.mumbaiindians.com/");
	        driver.close();
	    }
	}


