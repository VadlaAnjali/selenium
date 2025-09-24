package WebDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCloseAndQuit {

	public static void main(String[] args) throws InterruptedException {
		// Navigate to an application
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigating the application
		driver.get("https://shoppersstack.com/products_page/25");
		Thread.sleep(10000);
		
		//identify compare element and click on it
		driver.findElement(By.id("compare")).click();
		
		//close the window
		//driver.close();
		
		//quit the windows
		driver.quit();
	}
}
