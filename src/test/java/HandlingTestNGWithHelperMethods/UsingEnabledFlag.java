package HandlingTestNGWithHelperMethods;

import org.testng.annotations.Test;

public class UsingEnabledFlag {

	
	@Test(priority=2)
	public void login()
	{
		System.out.println("login");
	}
	
	@Test(enabled = false)
	public void register()
	{
		System.out.println("register");
	}
	
	@Test(priority=3 ,invocationCount = 3)
	public void create()
	{
		System.out.println("create");
	}

}
