package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelector {

	public static void main(String[] args) {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		
		//identify the search TF and pass the text
		driver.findElement(By.cssSelector("input[name=\"q\"]")).sendKeys("mobiles");
		
		//identify the search button and click on it
		driver.findElement(By.cssSelector("type=\"submit\"")).click();
		
		// close the browser
		driver.quit();

	}

}
