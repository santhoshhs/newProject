package demoQa;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class JavaScript
{
	WebDriver driver;
	@BeforeClass
	void launch()
	{
		driver=new ChromeDriver();
	}
	@Test
	void open()
	{
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		String win = driver.getWindowHandle();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500);");
	}
	
}
