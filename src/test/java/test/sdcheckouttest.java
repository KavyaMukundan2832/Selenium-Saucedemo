package test;

import org.testng.annotations.Test;

import base.sdbase;

public class sdcheckouttest extends sdbase {
	
	@Test
	public void fillForm() throws Exception
	{
		Thread.sleep(2000);
		test=extent.createTest("Fill checkoutform");
		ob3.form("Kavya", "Mukundan", "678001");
	}
	
	@Test
	public void screenshot() throws Exception
	{
		test=extent.createTest("Screenshot");
		ob3.ss();
	}
	
	@Test
	public void logOut() throws Exception
	{
		test=extent.createTest("LogOut");
		ob3.logout();
	}

}
