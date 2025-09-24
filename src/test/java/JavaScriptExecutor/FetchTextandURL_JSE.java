package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTextandURL_JSE {

	public static void main(String[] args) throws InterruptedException {
		// LAUNCH THE BROWSER
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		
		//fetch the title
		JavascriptExecutor js=(JavascriptExecutor)driver;
		System.out.println(js.executeScript("return document.title"));
		
		//fetch the url
		System.out.println(js.executeScript("return document.URL"));
		//refresh the webpage
		js.executeScript("history.go(0)");
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		

	}

}