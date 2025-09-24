package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingScrollBar {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an application
		driver.get("https://www.amazon.in/");
		
		Thread.sleep(3000);
		
		//Scroll the web page using hardcoded co-ordinates
		//1.downcast JSE with web driver ref variable
		JavascriptExecutor js=(JavascriptExecutor) driver;
		//2.execute the java script code
		js.executeScript("window.scrollBy(0,700)");
		
		//Scroll the webpage using element co-ordinates
		WebElement ele = driver.findElement(By.xpath("//h5[text()='Amazon Web Services']"));
		int xaxis=ele.getLocation().getX();
		int yaxis = ele.getLocation().getY();
		
		//js.executeScript("window.scrollBy("+xaxis+","+yaxis+")");
		
		//scroll the webpage using element ref variable.
		//js.executeScript("arguments[0].scrollIntoView(true)", ele);
		
		//scroll till bottom of the webpage
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		Thread.sleep(3000);
		//scroll till top of the web page
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)"); 
		
		Thread.sleep(3000);
		//close the browser
		driver.quit();

	}

}