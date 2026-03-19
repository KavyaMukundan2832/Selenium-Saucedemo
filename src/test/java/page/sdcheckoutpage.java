package page;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class sdcheckoutpage {
	
	WebDriver driver;
	
	@FindBy(name="firstName")
	WebElement fname;
	
	@FindBy(name="lastName")
	WebElement lname;
	
	@FindBy(name="postalCode")
	WebElement postal;
	
	@FindBy(name="continue")
	WebElement next;
	
	@FindBy(xpath="//button[@class=\"btn btn_action btn_medium cart_button\"]")
	WebElement finish;
	
	@FindBy(xpath="//*[@id=\"react-burger-menu-btn\"]")
	WebElement menu;
	
	@FindBy(xpath="//*[@id=\"logout_sidebar_link\"]")
	WebElement lg;
	
	
	public sdcheckoutpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void form(String first,String last,String zip)
	{
		fname.sendKeys(first);
		lname.sendKeys(last);
		postal.sendKeys(zip);
		next.click();
	}
	
	public void ss() throws Exception
	{
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("./Screenshots/ordersuccess.jpg"));
		Thread.sleep(8000);
		
	}
	
	public void logout() throws Exception
	{
		finish.click();
		menu.click();
		Thread.sleep(2000);
		lg.click();
		
	}

}
