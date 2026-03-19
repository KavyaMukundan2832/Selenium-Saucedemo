package test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.sdbase;

public class sdcarttest extends sdbase {
	
	@Test
	public void cartVerification() throws Exception
	{
		Thread.sleep(2000);
		test=extent.createTest("Cart text verification");
		ob2.cartTextVerification();
		Boolean act=ob2.cartTextVerification().contains("Your Cart");
		Assert.assertTrue(act,"Text not found");
	}
	
	@Test
	public void removeText() throws Exception
	{
		Thread.sleep(2000);
		test=extent.createTest("Remove button text");
		ob2.remove();
	}

}
