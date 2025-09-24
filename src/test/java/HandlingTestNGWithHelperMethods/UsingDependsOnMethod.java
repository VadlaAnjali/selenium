package HandlingTestNGWithHelperMethods;

import org.testng.annotations.Test;

public class UsingDependsOnMethod {

	@Test(dependsOnMethods = "register")
	public void login()
	{
		System.out.println("login");
	}
	
	@Test
	public void register()
	{
		System.out.println("register");
	}
	
	@Test(dependsOnMethods = "login")
	public void create()
	{
		System.out.println("create");
	}

}
