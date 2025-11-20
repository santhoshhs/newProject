package docter;

import java.io.IOException;

import org.openqa.selenium.WebDriver.Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class FirstScript extends Browsers
{
	
	@Test
	void launch1() throws InterruptedException, IOException
	{
	    driver = launch("chrome"); 
		driver.get(prop.getProperty("url"));
		Options opt = driver.manage();
		Thread.sleep(2000);
		opt.window().maximize();
		Thread.sleep(2000);
	}
	@Test
	void launch2() throws Exception
	{
		driver = launch("firefox");
		
		driver.get("https://www.sakraworldhospital.com/request-appointment.php");
		Options opt = driver.manage();
		Thread.sleep(2000);
		opt.window().maximize();
		
		Thread.sleep(2000);
		
	}
	@AfterMethod
	void closing()
	{
		
		driver.close();
	}
}
