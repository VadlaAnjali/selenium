package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingConfirmationPopups {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver = new ChromeDriver();
						
		//maximize the window
		driver.manage().window().maximize();
						
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
						
		//navigate to an application
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(2000);
		
		//identify confirm alert btn and click on it
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		Thread.sleep(3000);

		//switch thd driver control to confirm popup
		 Alert al = driver.switchTo().alert();
		 System.out.println(al.getText());
		 al.dismiss();
		Thread.sleep(3000);

		//identify the result and print the text
		WebElement res = driver.findElement(By.id("result"));
		System.out.println(res.getText());
		Thread.sleep(3000);
		
		driver.quit();

	}
}
