package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingChildWindowPopuosUsingScreenshot {

	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		
		//navigate to an application
		driver.get("https://www.shoppersstack.com/");
		
		//identify kids and mouseover the element
		WebElement mouseover = driver.findElement(By.id("kids"));
		Actions act = new Actions(driver);
		act.moveToElement(mouseover).perform();
		Thread.sleep(3000);
		
	


	}

}
