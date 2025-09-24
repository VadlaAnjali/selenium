package WebDriverMethods;

//import java.net.MalformedURLException;
//import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNavigateMethod {

	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigating the application
		driver.get("https://www.facebook.com/");
		
		//Navigating to previous page
		driver.navigate().back();
		Thread.sleep(3000);
		
		//Navigating to next page
		driver.navigate().forward();
		Thread.sleep(3000);
		
		//Navigating to refresh
		driver.navigate().refresh();
		Thread.sleep(3000);
		
		//Navigating to new Webpage
		driver.navigate().to("https://www.swiggy.com/");
		Thread.sleep(3000);
		
		//driver.navigate().to(new URL("https://www.flipkart.com/"));
	}

}

