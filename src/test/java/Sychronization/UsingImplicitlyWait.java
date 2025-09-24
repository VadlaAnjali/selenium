package Sychronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingImplicitlyWait {

	public static void main(String[] args) { //throws InterruptedException  
		//Launch the browser
				WebDriver driver = new ChromeDriver();
				
				//maximize the window
				driver.manage().window().maximize();
				
				//implicitlywait 
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

				//Navigate to an application
				driver.get("https://www.shoppersstack.com/");
				
				//identify login btn and click on it
				driver.findElement(By.id("loginBtn")).click();
				
				//Thread.sleep(2000);
		        
				//close the browser
				driver.quit();

	}

}
