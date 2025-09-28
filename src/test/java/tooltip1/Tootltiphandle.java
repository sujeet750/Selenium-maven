package tooltip1;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tootltiphandle 
{

	public static void main(String[] args) 
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String expectedtooltip="Log in to Facebook";
		String actualtooltip =driver.findElement(By.xpath("//a[text()='Log in']")).getAttribute("title");
		if(expectedtooltip.equals(actualtooltip))
		{
			System.out.println("Test pass");
		}
		else
		{
			System.out.println("Test Fail");
		}

	}

}
