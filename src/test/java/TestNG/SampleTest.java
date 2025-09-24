package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {
   
	@Test 
		public void sel()
		{
		//System.out.println("hello");
		//Reporter.log("hello");
		Reporter.log("hello", true);
		
		}
}
