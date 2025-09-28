package dataprovider;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataproviderdemo 
{
	@Test(dataProvider="Testdata")
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	@DataProvider(name="Testdata")
	public Object[][]dataprovidermethod()
	{
		return new Object[][] {{2,3},{3,4},{4,2}};
	}

}
