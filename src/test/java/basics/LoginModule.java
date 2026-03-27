package basics;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.Login;

public class LoginModule {
	
	
	
	
	@Test
	public void main() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Login log = new Login(driver);
		
		log.getUsername1().sendKeys("Admin");
		log.getPassword1().sendKeys("admin123");
		log.getLogin_button().click();
		
		
				
		
	}

}



