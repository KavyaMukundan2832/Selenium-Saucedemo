package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page.sdcartpage;
import page.sdcheckoutpage;
import page.sdhomepage;
import page.sdloginpage;

public class sdbase {
	
	public static WebDriver driver;
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
	public sdloginpage ob;
	public sdhomepage ob1;
	public sdcartpage ob2;
	public sdcheckoutpage ob3;
	@BeforeTest
	public void setUp()
	{
		reporter=new ExtentSparkReporter("./Reports/SauceDemoreport.html");
		reporter.config().setDocumentTitle("Saucedemoreport");
		reporter.config().setReportName("Full test");
		reporter.config().setTheme(Theme.DARK);
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Hostname", "Localhost");
		extent.setSystemInfo("OS", "windows10");
		extent.setSystemInfo("testername", "Kavya");
		extent.setSystemInfo("Browser Name", "chrome");
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void object()
	{
		ob=new sdloginpage(driver);
		ob1=new sdhomepage(driver);
		ob2=new sdcartpage(driver);
		ob3=new sdcheckoutpage(driver);
	}
	
	@AfterMethod
	public void aftmthd(ITestResult result) throws Exception
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "test case failed is"+result.getName());
			test.log(Status.FAIL, "test case failed is"+result.getThrowable());
			
		}else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "test case skipped is"+result.getName());
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "test case Passed is"+result.getName());
		}
		 
	}
	
	@AfterTest
	public void tearDown()
	{
		extent.flush();
		
		}

}
