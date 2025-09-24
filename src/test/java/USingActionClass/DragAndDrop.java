package USingActionClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
				
		driver.manage().window().maximize();
				
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		WebElement account = driver.findElement(By.id("credit2"));
		WebElement bank = driver.findElement(By.id("bank"));
		Actions act = new Actions(driver);
		act.dragAndDrop(account, bank).perform();
		Thread.sleep(3000);
		
		WebElement amount = driver.findElement(By.xpath(" //a[text()=' 5000']"));
		WebElement value = driver.findElement(By.id("amt7"));
		act.dragAndDrop(amount, value).perform();
		Thread.sleep(3000);
		
		WebElement sales = driver.findElement(By.id("credit1"));
		WebElement bank1 = driver.findElement(By.id("loan"));
		act.dragAndDrop(sales, bank1).perform();
		Thread.sleep(3000);
		
		WebElement amount1 = driver.findElement(By.xpath("  //a[text()=' 5000 ']"));
		WebElement value1 = driver.findElement(By.id("amt8"));
		act.dragAndDrop(amount1, value1).perform();
		Thread.sleep(3000);
		
		WebElement perfect = driver.findElement(By.id("equal"));
		System.out.println(perfect.getText());
		Thread.sleep(3000);
		
		driver.quit();
	}
}
