package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver){
		
		this.driver = driver;
		
	}
	
	By txt_username = By.id("user-name");
	By txt_password = By.id("password");
	By txt_login = By.id("login-button");
//	By errorMsg = By.xpath("//*[@id=\"login_button_container\"]/div/form/div[3]/h3/text()");
	
	public void setUsername(String user)
	{
		driver.findElement(txt_username).sendKeys(user);
	}
	public void setPassword(String pwd)
	{
		driver.findElement(txt_password).sendKeys(pwd);
	}
	public void ClickLogin()
	{
		driver.findElement(txt_login).click();
	}
	/*public String geterrormessage() {
		
		return driver.findElement(errorMsg).getText();
	}*/
	
	

}
