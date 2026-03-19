package test;




import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import base.sdbase;
import excelutilitis.excel;

public class sdlogintest extends sdbase {
	
	@Test
	public void invldLogin()
	{
	
	test=extent.createTest("Invalid Login");
	String xl="C:\\Users\\HOME\\Desktop\\datadriventestsaucedemo.xlsx";
	String Sheet="Sheet1";
	
	int rowCount=excel.getRowCount(xl, Sheet);
	
	for (int i=1;i<=rowCount;i++)
	{
		String uname=excel.getCellValue(xl, Sheet, i, 0);
		System.out.println("un "+uname);
		String pword=excel.getCellValue(xl, Sheet, i, 1);
		System.out.println("pw "+pword);
		ob.invalidLogin(uname, pword);
		String acturl=driver.getCurrentUrl();
		System.out.println(acturl);
		String expurl="https://www.saucedemo.com/inventory.html";
		if(acturl.contains(expurl))
		{
			System.out.println("pass");
		}else {
			System.out.println("fail");
		}
	}

}
	
	@Test
	public void vldLogin()
	{
		test=extent.createTest("Valid Login");
		ob.validLogin("standard_user", "secret_sauce");
		String acturl=driver.getCurrentUrl();
		System.out.println(acturl);
		String expurl="https://www.saucedemo.com/inventory.html";
		if(acturl.contains(expurl))
		{
			System.out.println("pass");
		}else {
			System.out.println("fail");
		}
	}
	
}
