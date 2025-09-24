package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingClassNameLoacator {

	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://www.facebook.com/");
		
		//identify the username TF and pass the text
		driver.findElement(By.className("_55r1")).sendKeys("selenium");
		
		//identify the password TF and pass the keys
		driver.findElement(By.className("_9npi")).sendKeys("abc123");
		
		//identify login btn and click on it
		driver.findElement(By.className("_4jy0")).click();
		Thread.sleep(1000);
		
		//close the browser
		driver.quit();	
	}

}
