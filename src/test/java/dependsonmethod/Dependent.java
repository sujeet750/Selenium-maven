package dependsonmethod;
//always run attribute if set true configuration method will be run even if one and more
//methods invoked previously failed or skipped
import org.testng.annotations.*;

import junit.framework.Assert;

public class Dependent 
{
	@Test(dependsOnMethods= {"openbrowser"})
	public void signIn()
	{
		System.out.println("Signin method excuted");
	}
	@Test()
	public void openbrowser()
	{
		System.out.println("openbrowser method excuted");
		Assert.assertTrue(false);//here if we fail the method dependent method not excuted
	}
	@Test(dependsOnMethods= {"signIn","openbrowser"},alwaysRun=true)
	public void logout()
	{
		System.out.println("logout method excuted");
	}

}
