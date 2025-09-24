package RelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingNear {

	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		WebDriver driver = new ChromeDriver();
				
		//maximize the window
		driver.manage().window().maximize();
				
		//navigate to an application
		driver.get("https://www.facebook.com/");
				
		//identify pswd TF
	    WebElement pswd = driver.findElement(By.id("pass"));
				
		//identify unTF
		WebElement un = driver.findElement(RelativeLocator.with(By.tagName("input")).near(pswd));
		Thread.sleep(1000);
				
		//identify login and click on it
		WebElement login = driver.findElement(RelativeLocator.with(By.tagName("button")).near(pswd));
		Thread.sleep(1000);
		
		un.sendKeys("selenium");
		pswd.sendKeys("abc123");
		login.click();
		Thread.sleep(3000);
				
	    //close the browser
		driver.quit();
		
		

	}

}
