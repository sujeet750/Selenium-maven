package dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dropdownhandleusingkeyanum 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://demoqa.com/select-menu");
		WebElement dd= driver.findElement(By.id("oldSelectMenu"));
		dd.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);
		dd.sendKeys(Keys.ARROW_DOWN);
		

	}

}
