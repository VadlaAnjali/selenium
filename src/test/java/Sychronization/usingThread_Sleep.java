package Sychronization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class usingThread_Sleep {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();

		//Navigate to an application
		driver.get("https://www.shoppersstack.com/");
		
		Thread.sleep(10000);
		
		//identify login btn and click on it
		driver.findElement(By.id("loginBtn")).click();
		
		Thread.sleep(1000);
		driver.quit();
	}

}
