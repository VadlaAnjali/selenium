package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingTagNameLocator {

	public static void main(String[] args) {
		// Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		
		//identify links on a web page
		List<WebElement> links=driver.findElements(By.tagName("a"));
		for(WebElement ele:links) {
			//System.out.println(ele);
			System.out.println(ele.getText());
		}
		//close the window
		driver.quit();
		
		
		

	}

}
