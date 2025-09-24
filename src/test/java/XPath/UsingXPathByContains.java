package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXPathByContains {

	public static void main(String[] args) throws InterruptedException {
		// //Launch the browser
		WebDriver driver = new ChromeDriver();
				
		//maximize the window
		driver.manage().window().maximize();
				
		//navigate the application
	    driver.get("https://www.facebook.com/");
	    
	    //Identify forgotten password link and click on it
	    //using xpath by contains-->using text
	    driver.findElement(By.xpath("//a[contains(text(),'Fo')]")).click();
	    
	    //identify TF  and pass the phno
	    //using xpath by contains-->using attribute
	    driver.findElement(By.xpath("//input[contains(@placeholder,'Email a')]")).sendKeys("9896875738");
	    
	    //identify search button and click on it
	    driver.findElement(By.xpath("//button[contains(@id,'di')]")).click();
	    
	    Thread.sleep(2000);
	  
	   //close the browser
	    driver.quit();
	}

}
