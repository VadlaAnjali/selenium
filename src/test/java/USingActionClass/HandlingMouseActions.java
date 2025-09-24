package USingActionClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseActions {

	public static void main(String[] args) throws InterruptedException {
		// Navigate to an application
		WebDriver driver = new ChromeDriver();
		
		//maximize the windows
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//identify right click element
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		//identify the right click element
		WebElement rightclick = driver.findElement(By.xpath("//span[text()='right click me']"));
		
		//create an object of action class and right click on an element
		Actions act = new Actions(driver);
		act.contextClick(rightclick).perform();
		
		Thread.sleep(2000);
		
		//refresh the window
		driver.navigate().refresh();
		
		//doble click 
		WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		act.contextClick(doubleclick).perform();
		
		Thread.sleep(2000);
		//close the browser
		driver.quit();
	}

}
