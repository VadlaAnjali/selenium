package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingLinkTextLocator {

	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://www.facebook.com/");
		
		//identify the forgotten password link and click on it
		driver.findElement(By.linkText("Forgotten password?")).click();
		Thread.sleep(1000);
		
		//driver.findElement(By.partialLinkText("Forgott")).click();
		//close the window
		//Thread.sleep(1000);
		driver.quit();	
	}
}
