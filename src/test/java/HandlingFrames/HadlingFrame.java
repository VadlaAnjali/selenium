package HandlingFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HadlingFrame {

		public static void main(String[] args) throws InterruptedException {
			// launch the browser
			WebDriver driver=new ChromeDriver();
			
			//maximize the window
			driver.manage().window().maximize();
			
			//implicitly wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			//navigate to an application
			driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
			Thread.sleep(3000);
			
			driver.switchTo().frame(0);
			//Thread.sleep(3000);
			
			
			//WebElement ele = driver.findElement(By.xpath("//iframe"));
			//driver.switchTo().frame(ele);
			Thread.sleep(3000);
			
			driver.findElement(By.id("username")).sendKeys("selenium");
			driver.findElement(By.id("password")).sendKeys("abc123");
			driver.findElement(By.id("submitButton")).click();
			Thread.sleep(3000);
			
			driver.quit();
		}
}

