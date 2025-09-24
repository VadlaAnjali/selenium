package USingActionClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingMouseOveringAndScroll {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.amazon.in/");
		
		WebElement mouseover = driver.findElement(By.xpath("//span[text()='Prime']"));
		Actions act = new Actions(driver);
		act.moveToElement(mouseover).perform();
		Thread.sleep(3000);
		
		WebElement join = driver.findElement(By.id("pin-flyout-cta-button"));
		act.click(join).perform();
		Thread.sleep(2000);
		
		act.scrollByAmount(0, 1000).perform();
		Thread.sleep(2000);
		
		WebElement music = driver.findElement(By.xpath("//h3[text()='Prime Music']"));
		act.moveToElement(music).perform();
		
		driver.quit();
		
		
		
	
	}

}
