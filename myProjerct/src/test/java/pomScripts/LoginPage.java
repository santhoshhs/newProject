package pomScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) 
	{
		this.driver=driver;
	}
	public void setUserName(String user)
	{
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys(user);
		
	}
	public void setEmail(String email)
	{
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(email);
	}
	public void setPassword(String pwd)
	{
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys(pwd);
	}
	
	public  void eyeIcon()
	{
		
		driver.findElement(By.xpath("//form[@action='#']//div//section//span//span//*[name()='svg']")).click();
		
	}
	public  void register()
	{
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
	}

	
}
