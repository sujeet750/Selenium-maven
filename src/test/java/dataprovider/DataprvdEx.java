package dataprovider;
//dataprovider :-- dataprovider is one of the annotation in testng
//data provider return type is 2 dimension Array of object
//we can run same test case of diffrent kind of data
//Annotation method (@Dataprovider) will return 2 dimension array of object
//Dataprovider is also used to provide the data of test method
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
public class DataprvdEx 
{
	@DataProvider(name="searchdataset")
	public Object[][]searchData()
	{
		Object[][] searchkeyword=new Object[3][2];
		searchkeyword[0][0]="India";
		searchkeyword[0][1]="Qutubminar";
		searchkeyword[1][0]="Agra";
		searchkeyword[1][1]="Tajmahal";
		searchkeyword[2][0]="Hyderabad";
		searchkeyword[2][1]="charminar";
		return searchkeyword;
		
	}
  @Test(dataProvider="searchdataset")
  public void googlesearch(String city ,String monument)
  {
	  ChromeDriver driver = new ChromeDriver();
	  driver.get("https://www.google.com/");
	  WebElement searchbox =driver.findElement(By.name("q"));
	  searchbox.sendKeys(city+" "+monument);
	  WebElement dd=driver.findElement(By.name("btnK"));
	  dd.click();
	  
  }
}
