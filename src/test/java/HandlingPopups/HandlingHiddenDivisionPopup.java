package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingHiddenDivisionPopup {
	public static void main(String[] args) throws InterruptedException {
			// launch the browser
			WebDriver driver=new ChromeDriver();
			//maximize the window
			driver.manage().window().maximize();
			//implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			//navigate to an application
			driver.get("https://www.makemytrip.com/");
			Thread.sleep(3000);
			//close the pop up 
			driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
			Thread.sleep(3000);
			//identify fron place
	        driver.findElement(By.xpath("//span[text()='From']")).click();
	        driver.findElement(By.xpath("//div[text()='DEL']")).click();
	        Thread.sleep(3000);
	        //identify to place
	        driver.findElement(By.xpath("//span[text()='To']")).click();
	        driver.findElement(By.xpath("//div[text()='BOM']")).click();
	        Thread.sleep(3000);
	        // identify depature date
	        driver.findElement(By.xpath("//div[@aria-label='Wed Sep 10 2025']")).click();
	        //identify 
	        driver.findElement(By.xpath("//span[text()='Return']")).click();
	        driver.findElement(By.xpath("//div[@aria-label='Fri Oct 10 2025']")).click();

	        Thread.sleep(3000);
	        driver.quit();
	        
		}
}

