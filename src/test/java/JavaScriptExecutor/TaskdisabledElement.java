package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskdisabledElement {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//navigate to an application
		driver.get("https://demoapps.qspiders.com/ui/button");
		Thread.sleep(3000);
		
		//identify the disable element and click on it
		WebElement disable = driver.findElement(By.xpath("//a[text()='Disabled']"));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", disable);
		Thread.sleep(3000);
		WebElement checkbox = driver.findElement(By.id("submit"));
		js.executeScript("arguments[0].checked=true", checkbox);
		checkbox.click();
		Thread.sleep(3000);
		WebElement submit = driver.findElement(By.id("submitButton"));
		js.executeScript("arguments[0].click()", submit);
		Thread.sleep(3000);
		driver.quit();

	}

}
