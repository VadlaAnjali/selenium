package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGettermethods {

	public static void main(String[] args) {
		//launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.facebook.com/");
		
		//identify forgotten link
		 WebElement forgotten = driver.findElement(By.linkText("Forgotten password?"));
		 
		 //fetch the text
		 System.out.println(forgotten.getText());
		 
		 //fetch the tagname
		 System.out.println(forgotten.getTagName());
		 
		 //fetch the attribute
		 //System.out.println(forgotten.getAttribute("id"));
		 
		 //fetch the size
		 System.out.println(forgotten.getSize());
		 
		 //fetch the location
		 System.out.println(forgotten.getLocation()); 
		 
		 //fetch the dimension
		 System.out.println(forgotten.getRect().getDimension());
		 
		 //fetch the point
		 System.out.println(forgotten.getRect().getPoint());
		 
		 //fetch the cssValue
		 System.out.println(forgotten.getCssValue("color"));
		 
		 //close the browser
		 driver.quit();
		 
		
	}

}
