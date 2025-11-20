package demoQa;

import java.awt.AWTException;
import java.awt.Robot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollActions {
	public static void main(String[] args) throws AWTException, InterruptedException {
		
		String url="https://www.Netflix.com";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.click();                     
		Thread.sleep(2000);
		for(int i=1;i<=20;i++)
		{
			act.scrollByAmount(0, 100).perform();
			Thread.sleep(100);
		}
		
		
		
		
		
	}

}
