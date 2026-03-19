package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class sdhomepage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")
	WebElement sorting;
	
	
	
	public sdhomepage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String textVerification()
	{
		String src=driver.getPageSource();
		return src;
	}
	
	public void cartButtonVerification() throws Exception
	{
		List<WebElement>button=driver.findElements(By.xpath("//button[@class=\"btn btn_primary btn_small btn_inventory \"]"));
		for(WebElement w:button)
		{
			String buttonname=w.getAttribute("name");
			Boolean result=w.isEnabled();
			if(result)
			{
				System.out.println("The button with name "+buttonname+" is enabled");
			}else {
				System.out.println("Button "+buttonname+" not enabled");
			}
			
		}
		Thread.sleep(2000);
		
}
	
	public void sortBy()
	{
		sorting.click();
		Select s=new Select(sorting);
		s.selectByVisibleText("Price (low to high)");
		System.out.println("Sorted by price low to high");
	}
	
	public void addToCart()
	{
		List<WebElement>button=driver.findElements(By.xpath("//button[@class=\"btn btn_primary btn_small btn_inventory \"]"));
		for(WebElement w:button)
		{
			w.click();			
		}
		
		
	}
	

}
