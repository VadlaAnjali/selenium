package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAxes {

	public static void main(String[] args) {
		//Launch the browser
	    WebDriver driver = new ChromeDriver();
						
	    //maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		
		//Identify Search TF and pass the the text
		driver.findElement(By.name("q")).sendKeys("mobiles"+Keys.ENTER);
		
		//identify dynamic element using ancestor and descendant axes
		WebElement price = driver.findElement(By.xpath("//div[text()='REDMI A3X (Olive Green, 128 GB)']/ancestor::div[@class=\"yKfJKb row\"]/descendant::div[@class=\"Nx9bqj _4b5DiR\"]"));
		System.out.println(price.getText());
		
		//using parent and child axes
		
		//using following and preceding sibling
		
		//close the browser
		driver.quit();
	}

}
