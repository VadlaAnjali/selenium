package DataProvider;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class UsingDataProviders {
	@Test(dataProvider = "data")
	public void loginTest(String un,String psd) {
		System.out.println(un+" "+psd);
	}
	
	@DataProvider
	public Object[][] data() {
		Object[][] obj=new Object[2][2];
		
		obj[0][0]="un1";
		obj[0][1]="psd1";
		
		obj[1][0]="un2";
		obj[1][1]="psd2";
		
		return obj;
		
	}

}