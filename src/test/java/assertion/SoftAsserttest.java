package assertion;
//softAssert :-- in case of Soft Assert if expected and Actual behaviour are not same programm will never stop
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAsserttest 
{
	@Test
	public void display()
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		String actualtitle="Facebook – log in or sign upp";
		String expectedtitle=driver.getTitle();
		SoftAssert s1= new SoftAssert();
		s1.assertEquals(expectedtitle, actualtitle);
		System.out.println("test98");
		
		
	}

}
