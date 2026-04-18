package tests;



import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testlogin()
    {
        LoginPage Lp = new LoginPage(driver); // ✅ uses BaseTest driver

        Lp.setUsername("standard_user");
        Lp.setPassword("secret_sauce");
        Lp.ClickLogin();

        Assert.assertEquals(driver.getTitle(), "Swag Labs");
    }
}
	
/*	@Test
	public void invalidlogin()
	{
		
		LoginPage Lp = new LoginPage(driver);
		Lp.setUsername("standard_user");
		Lp.setPassword("sauce");
		Lp.ClickLogin();
		
		Assert.assertEquals(Lp.geterrormessage(),"Epic sadface: Username and password do not match any user in this service");	
		
	}
	@Test
	public void emptylogin()
	{
		
		LoginPage Lp = new LoginPage(driver);
		Lp.ClickLogin();
		
		Assert.assertEquals(Lp.geterrormessage(), "Epic sadface: Username is required");	
		
	}*/
	
	
		
	

