package diffrentbrowsertablaunch;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Sslcertification 
{

	public static void main(String[] args) 
	{
		ChromeOptions option = new ChromeOptions();
		option.setAcceptInsecureCerts(true);
		ChromeDriver driver= new ChromeDriver(option);
		driver.get("https://expired.badssl.com/");
		driver.manage().window().maximize();

	}

}
