package HandlingTestNGWithHelperMethods;

import org.testng.annotations.Test;

public class UsingPriorityFlag {

	@Test
	public void login()
	{
		System.out.println("login");
	}
	
	@Test
	public void register()
	{
		System.out.println("reg");
	}
	
	@Test
	public void create()
	{
		System.out.println("create");
	}
}
