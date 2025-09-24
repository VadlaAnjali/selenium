package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIdLocators {

	public static void main(String[] args) {
		//launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://www.facebook.com/");
		
		//identify the username TF and pass the text
		driver.findElement(By.id("email")).sendKeys("selenium");
		
		//identify the password TF and pass the keys
		driver.findElement(By.id("pass")).sendKeys("abc123");
		
		//identify login btn and click on it
		driver.findElement(By.name("login")).click();
		
		//close the browser
		driver.quit();
		
		
	}

}
