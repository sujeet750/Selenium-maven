package dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdwonbasicway 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://demoqa.com/select-menu");
		WebElement dd= driver.findElement(By.id("oldSelectMenu"));
		Select s1= new Select(dd);
		//Thread.sleep(2000);
		s1.selectByIndex(1);
		
		

	}

}
