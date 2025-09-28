package scrolling;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HorizentalScroll 
{

	public static void main(String[] args) 
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/slider");
		driver.manage().window().maximize();
		Actions a1= new Actions(driver);
		a1.scrollByAmount(600, 0).perform();
		
		

	}

}
