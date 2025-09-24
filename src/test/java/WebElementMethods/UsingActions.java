package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingActions {

	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(4000);
		//identify search TF and enter the text
		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		Thread.sleep(4000);
		//clear the element
		driver.findElement(By.xpath("//input[@value=\"Search store\"]")).clear();
		Thread.sleep(4000);
		//identify search TF and enter the text
		driver.findElement(By.id("small-searchterms")).sendKeys("computer");
		Thread.sleep(4000);
		//identify search button and click on it
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).submit();
		Thread.sleep(4000);
		//identify checkbox and click on it
		driver.findElement(By.id("As")).click();
		Thread.sleep(4000);
		driver.findElement(By.id("Isc")).click();
		Thread.sleep(4000);
		driver.findElement(By.id("Sid")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//input[@class=\"button-1 search-box-button\"]")).submit();
		driver.quit();
		

	}

}
