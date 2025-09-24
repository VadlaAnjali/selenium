package TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
//import org.testng.Reporter;
import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;

public class LaunchZomatoApplication extends BaseClass{
	@Parameters("browser")
	@Test(groups = "reg")
	public void amazon(String BROWSER) throws InterruptedException {
		//launch the browser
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
							
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
							
		//navigate to an application
		driver.get("https://www.zomato.com/");
		System.out.println("zomato");
		//Reporter.log("zomato");
		Thread.sleep(3000);
		
	   //close the browser
		driver.quit();
		

	}

}
