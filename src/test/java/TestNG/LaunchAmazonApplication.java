package TestNG;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Reporter;

public class LaunchAmazonApplication extends BaseClass {

	@Parameters("browser")
	@Test(groups = "st")
	public void amazon(String BROWSER) throws InterruptedException{
		// launch the browser
		WebDriver driver=null;
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}
		else if(BROWSER.equals("firefox")) {
			driver= new FirefoxDriver();
		}
		else if(BROWSER.equals("edge")){
			driver=new EdgeDriver();
		}
		else{
			driver=new ChromeDriver();
		}
		
							
		//maximize the window
		driver.manage().window().maximize();
							
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
							
		//navigate to an application
		driver.get("https://www.amazon.in/");
 
		System.out.println("amazon");
		//Reporter.log("amazon");
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}

	

}
