package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AddToCartPage;
import pages.CheckOutPage;
//import pages.LoginPage;
import pages.LoginPage;

public class CheckOutTest extends BaseTest {
	
	
    @Test
	public void checkout()
	
	{
		LoginPage Lp = new LoginPage(driver); // ✅ uses BaseTest driver

        Lp.setUsername("standard_user");
        Lp.setPassword("secret_sauce");
        Lp.ClickLogin();

        Assert.assertEquals(driver.getTitle(), "Swag Labs");
		
		AddToCartPage Hp = new AddToCartPage(driver);
		Hp.Addproduct();
		Hp.ClickCartlogo();
		Assert.assertEquals(Hp.getText(),"Your Cart");
		
		Hp.ClickCheckout();
		
		Assert.assertEquals(Hp.getText(),"Checkout: Your Information");
		
		
		CheckOutPage checkout = new CheckOutPage(driver);
		checkout.setfname("Senthamil");
		checkout.setlname("Bala");
		checkout.setpcode("609876");
		checkout.Checkout();
		checkout.click();
		
		Assert.assertEquals(checkout.getText(), "Thank you for your order!");
		
	}

}
