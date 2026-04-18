package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class AddToCartPage {
	
	WebDriver driver;
	
	//Constructors
	public AddToCartPage(WebDriver driver)
	{
		this.driver = driver;
	}

	//Locators
	
	By add_to_cart1 = By.id("add-to-cart-sauce-labs-fleece-jacket");
	By add_to_cart2 = By.id("add-to-cart-test.allthethings()-t-shirt-(red)");
	
	By GotoCart = By.xpath("//*[@id=\"shopping_cart_container\"]/a");
    By Checkout = By.id("checkout");
    
    By text1 = By.xpath("//*[@id=\"header_container\"]/div[2]/span");
	
	//Action Methods
	public void Addproduct()
	{
		driver.findElement(add_to_cart1).click();
		driver.findElement(add_to_cart2).click();
	}
	public void ClickCartlogo()
    {
    	driver.findElement(GotoCart).click();
    	
    }
    public void ClickCheckout()
    {
    	driver.findElement(Checkout).click();
    }
	public String getText()
	{
		return driver.findElement(text1).getText();
	}
}
