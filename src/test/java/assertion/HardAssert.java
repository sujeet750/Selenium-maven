package assertion;
//Assertion :-- comparing expected and actual behaviour
//if expected and actual are same then its pass
//in case of hard assert if expected and actual behaviour are not same programm will stop there

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class HardAssert 
{
	@Test
	public void add()
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		String actualtitle="Facebook – log in or sign up";
		String expected= driver.getTitle();
		//driver.close();
		Assert.assertEquals(expected, actualtitle);
		System.out.println("test55");
	}

}
