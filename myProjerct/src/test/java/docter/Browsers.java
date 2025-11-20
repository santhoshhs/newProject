package docter;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Browsers 
{
	WebDriver driver;
	Properties prop;
	 WebDriver launch(String name) throws IOException
	{
		Browsers br = new Browsers();
		switch(name)
		{
		    case "chrome" :{
		    	               driver = new ChromeDriver();
		    	               break;
		                    }
		    case "firefox" :{
		    					driver = new FirefoxDriver();
		    					 break;
		                    }
		    default :{
		    	         
		    	System.out.println("Mention browser to launch");
		       }
		}
		 prop = new Properties();
		FileInputStream fl = new FileInputStream(System.getProperty("user.dir")+"//src//test//resources//project.properties");
		prop.load(fl);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		return driver;
	}
}
