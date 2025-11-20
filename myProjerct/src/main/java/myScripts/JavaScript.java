package myScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class JavaScript 
{
	WebDriver driver;
	@BeforeClass
	 void print()
	 {
		 driver = new ChromeDriver();
	 }
	
	@Test
	void launch()
	{
		driver.get("https://www.flipkart.com");
		
	}

}
