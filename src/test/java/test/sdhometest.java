package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.sdbase;

public class sdhometest extends sdbase {
	

	
	@Test
	public void txtVerification() throws Exception
	{
		test=extent.createTest("Txt Verfication");
		Thread.sleep(2000);
		Boolean act=ob1.textVerification().contains("Swag Labs");
		Assert.assertTrue(act, "Text not found");
	}
	
	@Test
	public void buttonVerification() throws Exception
	{
		test=extent.createTest("Cart Button Verification");
		ob1.cartButtonVerification();
	}
	
	@Test
	public void sortDropdown()
	{
		test=extent.createTest("Sorting");
		ob1.sortBy();
	}
	
	@Test(dependsOnMethods="sortDropdown")
	public void addProducts() throws Exception
	{
		Thread.sleep(2000);
		test=extent.createTest("Add products to cart");
		ob1.addToCart();
	}

}
