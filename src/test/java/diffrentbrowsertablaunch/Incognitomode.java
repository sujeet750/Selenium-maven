package diffrentbrowsertablaunch;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Incognitomode 
{

	public static void main(String[] args) 
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions option = new ChromeOptions();
		option.addArguments("Incognito");
		ChromeDriver driver = new ChromeDriver(option);
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.quit();

	}

}
