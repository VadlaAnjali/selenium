package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingClassLocator {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(10000);
		
		//identify the name textfield and pass the text
		driver.findElement(By.name("name")).sendKeys("selenium");
		
		//identify the email textfield and pass the text
		driver.findElement(By.name("email")).sendKeys("abc123@gmail.com");
		
		//identify the password textfield and pass the text
		driver.findElement(By.name("password")).sendKeys("abc123");
		Thread.sleep(3000);
		
		//close the window
		driver.quit();
	}

}
