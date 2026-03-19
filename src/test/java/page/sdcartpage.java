package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class sdcartpage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement cart;
	
	@FindBy(xpath="//*[@id=\"checkout\"]")
	WebElement checkout;	
	
	
	public sdcartpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String cartTextVerification()
	{
		cart.click();
		String src=driver.getPageSource();
		return src;
	}
	
	public void remove()
	{
		List<WebElement>removebuttons=driver.findElements(By.xpath("//button[@class=\"btn btn_secondary btn_small cart_button\"]"));
		for(WebElement w:removebuttons)
		{
			String text=w.getText();
			System.out.println("Button text is "+text);
			Assert.assertEquals(text, "Remove");
		}
		
		checkout.click();
	}
	
	
	

}
