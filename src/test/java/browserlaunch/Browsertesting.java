package browserlaunch;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Test;

public class Browsertesting 
{

	@Test
	public static void test() 
	{
		ChromeOptions option= new ChromeOptions();
		option.addArguments("--disable-notification");
		ChromeDriver driver= new ChromeDriver(option);
		FluentWait<ChromeDriver> f1= new FluentWait<ChromeDriver>(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(1)).ignoring(NullPointerException.class);
		f1.until(ExpectedConditions.titleIs("MKT"));
		driver.get("https://www.justdial.com/");
		driver.manage().window().maximize();

	}

}
