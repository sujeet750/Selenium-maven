package diffrentbrowsertablaunch;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hiddenelementinselenium 
{

	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.letskodeit.com/practice");
		Thread.sleep(3000);
		//WebElement d=driver.findElement(By.id("hide-textbox"));
		//d.click();
		//JavascriptExecutor js= (JavascriptExecutor)driver;
		//js.executeScript("document.getElementById('show-textbox').value='');
		
		

	}

}
