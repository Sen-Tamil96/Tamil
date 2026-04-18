package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

	 protected WebDriver driver;
	
	
	@BeforeMethod
	public void setup()

	{
		
		 ChromeOptions options = new ChromeOptions();
	        options.addArguments("--disable-notifications");
	        options.addArguments("--disable-popup-blocking");

	        driver = new ChromeDriver(options); // ✅ create ONLY ONCE

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
	        driver.get("https://www.saucedemo.com");
	}
	
   @AfterMethod
	
	public void tearDown()
   {
		driver.quit();
    }
   
}