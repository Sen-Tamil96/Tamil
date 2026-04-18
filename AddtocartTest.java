package tests;


import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AddToCartPage;
import pages.LoginPage;

public class AddtocartTest extends BaseTest{
	
	
	@Test
	public void addProduct()
	
	{
		LoginPage Lp = new LoginPage(driver); // ✅ uses BaseTest driver

        Lp.setUsername("standard_user");
        Lp.setPassword("secret_sauce");
        Lp.ClickLogin();

        Assert.assertEquals(driver.getTitle(), "Swag Labs");
		
		AddToCartPage Hp = new AddToCartPage(driver);
		Hp.Addproduct();
		Hp.ClickCartlogo();
		Hp.ClickCheckout();
		
		Assert.assertEquals(Hp.getText(),"Checkout: Your Information");
	}

	
}
	


