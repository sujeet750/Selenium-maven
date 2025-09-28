package testng;

import org.testng.annotations.*;

public class TestngExcution 
{
	@Test(dependsOnMethods= {"openbrowser"})
	public void signin()
	{
		System.out.println("Signin application");
	}
	@Test
	public void openbrowser()
	{
		System.out.println("open browser application");
	}
	@Test(dependsOnMethods= {"signIn","openbrowser"},alwaysRun=true)
	public void logout()
	{
		System.out.println("logout application");
	}

}
