package pomScripts;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.cucumber.java.After;

public class LoginTest {
	
	WebDriver driver;
	
	@BeforeClass
    	void setup()
    	{
    		driver=new ChromeDriver();
    		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
    		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    		driver.manage().window().maximize();
    		
    	}
	@Test
	public void testLogin() throws InterruptedException
	{
		LoginPage lg = new LoginPage(driver);
		lg.setUserName("abc");
		lg.setEmail("abc123@gmail.com");
		lg.setPassword("1234");
		lg.eyeIcon();
		lg.register();
		
		
		Thread.sleep(7000);
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}

}
