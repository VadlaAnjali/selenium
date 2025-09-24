package Sychronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.FluentWait;

public class UsingFluentWait {

	public static void main(String[] args) {
		//Launch the browser
		WebDriver driver = new ChromeDriver();
				
		//maximize the window
		driver.manage().window().maximize();
		
		//fluent wait
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(10));
		wait.pollingEvery(Duration.ofSeconds(1));
		wait.ignoring(Exception.class);
		
		//navigate to an application
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		//condition
		WebElement un = driver.findElement(By.id("name"));
		un.sendKeys("selenium");
      
		//close the browser
	    driver.quit();
	}

}
