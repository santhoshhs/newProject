package testData;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProprtyData {

	public static Properties prop;	
	static FileReader read;  
	public  static WebDriver driver;
		static {
		System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
		 driver=new ChromeDriver();
		}

	static {
 		try {
			read = new FileReader("./propertyFiles/properties");
			prop=new Properties();
			prop.load(read);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
		public static String getProperties(String key)
		{
			return prop.getProperty(key);
		}
	

}
