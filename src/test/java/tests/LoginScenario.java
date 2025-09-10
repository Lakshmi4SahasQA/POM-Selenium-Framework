package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.CheckoutInfoPage;
import pages.Loginpage;
import pages.ShoppingPage;
import utils.ConfigReader;
import utils.TestBase;

public class LoginScenario extends TestBase 
{
	@Test
	public void tc_1_login_validate() throws Exception 
	{
		Loginpage lp = new Loginpage(driver);
		lp.username("standard_user");
		lp.password("secret_sauce");
		lp.login();
		CartPage cart = new CartPage(driver);
		cart.addcart();
		cart.viewcart();
		CheckoutInfoPage co = new CheckoutInfoPage(driver);
		co.Info();
		ShoppingPage sp = new ShoppingPage(driver);
		sp.shopping();
		String finalmsg = sp.ConfirmationText();
		Assert.assertEquals(driver.getTitle(), "Swag Labs");
		Assert.assertEquals(finalmsg, "Thank you for your order!");

				
	}

}
