package myTestCase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import myScripts.Sample1;

public class Case1  {
	
	@Test
	void disp() {
		Sample1 s = new Sample1(); 
		Assert.assertEquals(-1,s.login("abc", "123"));
		WebDriver driver = new ChromeDriver();
	}
	@Test
	void disp2() {
		Sample1 s = new Sample1();
		Assert.assertEquals(1,s.login("abc", "1234"));
	}

}
