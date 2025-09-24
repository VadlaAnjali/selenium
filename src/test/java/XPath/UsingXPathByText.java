package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXPathByText {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver = new ChromeDriver();
				
		//maximize the window
		driver.manage().window().maximize();
				
		//navigate the application
	    driver.get("https://www.facebook.com/");
	    
	    //identify header and print the text
	    WebElement header = driver.findElement(By.xpath("//h2"));
	    System.out.println(header.getText());
	    
	    //identify un TF using xpath by attribute and pass the text
	    driver.findElement(By.xpath("//input[@data-testid=\"royal-email\"]")).sendKeys("selenium");
	    
	    //identify password TF and pass the text
	    driver.findElement(By.xpath("//input[@data-testid=\"royal-pass\"]")).sendKeys("abc123");
	    
	    //identify the login button and click on it
	    driver.findElement(By.xpath("//button[@name=\"login\"]")).click();
	    
	    Thread.sleep(3000);
	  		
	    //close the browser
	  	//driver.quit();
	}

}
