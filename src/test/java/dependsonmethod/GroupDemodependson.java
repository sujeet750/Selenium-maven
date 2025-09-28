package dependsonmethod;

import org.testng.annotations.*;

public class GroupDemodependson 
{
	@Test(dependsOnGroups="sanity")
	public void testMethod()
	{
		System.out.println("this is test method");
	}
	@Test(groups= {"sanity"})
    public void grouptestOne()
    {
    	System.out.println("this is groupof sanity test testone");
    }
    @Test(groups= {"sanity"})
    public void grouptestTwo()
    {
    	System.out.println("this is groupof sanity test testtwo");
    }
    @Test(groups= {"sanity"})
    public void grouptestThree()
    {
    	System.out.println("this is groupof sanity test testthree");
    }
}
