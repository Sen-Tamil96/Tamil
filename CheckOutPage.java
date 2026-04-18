package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutPage {
	
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver)
	{
		this.driver = driver;
	}
	//Locators
	By fname = By.id("first-name");
	By lname = By.id("last-name");
	By pcode = By.id("postal-code");
	By clkcontinue = By.id("continue");
	By complete = By.id("finish");
	By text1 = By.xpath("//*[@id=\"checkout_complete_container\"]/h2");
	
	public void setfname(String name1)
	{
		driver.findElement(fname).sendKeys(name1);
	}
	public void setlname(String name2)
	{
		driver.findElement(lname).sendKeys(name2);
	}
	public void setpcode(String code)
	{
		driver.findElement(pcode).sendKeys(code);
	}
	public void Checkout()
	{
		driver.findElement(clkcontinue).click();
	}
	public void click()
	{
		driver.findElement(complete).click();
	}
	public String getText()
	{
		return driver.findElement(text1).getText();
}

}
