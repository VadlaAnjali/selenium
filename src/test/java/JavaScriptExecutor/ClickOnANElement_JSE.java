package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnANElement_JSE {

	public static void main(String[] args) throws InterruptedException {
		// LAUNCH THE BROWSER
		WebDriver driver=new ChromeDriver();
		//Maximize the window
		driver.manage().window().maximize();
		//Implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//Navigate to an application
		driver.get("https://www.facebook.com/");
		
		//identify the email tf and pass the text
		WebElement email = driver.findElement(By.id("email"));
		
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value=arguments[1]", email,"selenium@gmail.com");
		Thread.sleep(3000);
		WebElement pswd = driver.findElement(By.id("pass"));
		js.executeScript("arguments[0].value=arguments[1]", pswd,"abc123");
		Thread.sleep(3000);
		
		WebElement login=driver.findElement(By.name("login"));
		js.executeScript("arguments[0].click()", login);
		Thread.sleep(3000);
		//close the browser
		driver.quit();
		

	}

}