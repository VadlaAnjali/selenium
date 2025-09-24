package RelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingToRightOfAndToLeftOf {

	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		WebDriver driver = new ChromeDriver();
				
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		
		//identify cart button/link
		WebElement cart = driver.findElement(By.linkText("Cart"));
		
		//using cart identify "login" btn and click on it
		driver.findElement(RelativeLocator.with(By.tagName("a")).toLeftOf(cart)).click();
		Thread.sleep(3000);
		
		//Navigate back to home page
		driver.navigate().back();
		Thread.sleep(3000);
		
		//handle login popup
		driver.findElement(By.xpath("//span[@role=\"button\"]")).click();
		
		//identify cart link 
		WebElement cart_01 = driver.findElement(By.linkText("Cart"));
		Thread.sleep(1000);
		
		
		//using cart identify "become a seller"and click on it
		driver.findElement(RelativeLocator.with(By.tagName("a")).toRightOf(cart_01)).click();
		
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}

}
