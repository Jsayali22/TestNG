package basics;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class CreateDependancy {
		
		    @Test(dependsOnMethods = "createAcc")
		    public void updateAcc() {
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		        driver.get("https://www.royalchallengers.com/");
		        driver.close();
		    }

		    @Test(dependsOnMethods = "createAcc")
		    public void deleteAcc() {
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		        driver.get("https://www.chennaisuperkings.com/");
		        driver.close();
		    }

		    @Test
		    public void createAcc() {
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		        driver.get("https://www.mumbaiindians.com/");
		        driver.close();
		    }
		}





