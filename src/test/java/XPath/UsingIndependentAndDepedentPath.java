package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIndependentAndDepedentPath {

	public static void main(String[] args) {
		//Launch the browser
	    WebDriver driver = new ChromeDriver();
						
	    //maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		
		//identify search TF and pass the text
		driver.findElement(By.name("q")).sendKeys("toys"+ Keys.ENTER);
		
		//Identify the price and print
		WebElement price = driver.findElement(By.xpath("//a[contains(text(),'LEGAL LOVE C')]/../a[@class=\"DMMoT0\"]/div/div[@class=\"Nx9bqj\"]"));
		System.out.println(price.getText());	
		
		//close the browser
		driver.quit();

	}

}
