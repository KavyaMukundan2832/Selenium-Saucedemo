package page;


import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class sdloginpage {
	
	WebDriver driver;
	
	@FindBy(name="user-name")
	WebElement un;
	
	@FindBy(name="password")
	WebElement pw;
	
	@FindBy(name="login-button")
	WebElement login;
	
	public sdloginpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void invalidLogin(String uname,String pword)
	{
		un.clear();
		un.sendKeys(uname);
		pw.clear();
		pw.sendKeys(pword);
		login.click();
		
	}
	
	public void validLogin(String username,String password)
	{
		un.clear();
		un.sendKeys(username);
		pw.clear();
		pw.sendKeys(password);
		login.click();
	}
	
	

}
