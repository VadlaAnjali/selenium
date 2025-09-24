package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDisableElement {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an application
		driver.get("file:///C:/Users/ramak/OneDrive/Desktop/HTML/Samplewebpage.html");
		Thread.sleep(3000);
		
		//identify the disabled username tf and pass the text.
		WebElement untf = driver.findElement(By.id("User"));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].value=arguments[1]", untf,"selenium");
		
		Thread.sleep(3000);
		//identify the disabled login button and click on it
		WebElement login = driver.findElement(By.id("Login"));
		js.executeScript("arguments[0].checked=true", login);
		Thread.sleep(3000);
		
		login.click();
		
		Thread.sleep(3000);
		//close the browser
		driver.quit();

	}

}
