package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClassog {
	
	WebDriver driver;
	
	@BeforeClass
	public void preCondition() throws InterruptedException {
		
		String browser = "Chrome";
        if (browser.equals("Chrome")) {
            driver = new ChromeDriver();
        }
        else if (browser.equals("Edge")) {
            driver = new EdgeDriver();
        }
        else if (browser.equals("FireFox")) {
            driver = new FirefoxDriver();
        }
        
        
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("https://demowebshop.tricentis.com/");
    }
@BeforeMethod

public void login() {
	
}

	}


