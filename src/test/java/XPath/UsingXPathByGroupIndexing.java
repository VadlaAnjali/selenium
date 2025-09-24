package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXPathByGroupIndexing {

	public static void main(String[] args) throws InterruptedException {
		        //Launch the browser
				WebDriver driver = new ChromeDriver();
						
				//maximize the window
				driver.manage().window().maximize();
						
				//navigate the application
			    driver.get("https://www.facebook.com/");
			    
			    
			    //Identify UN TF using group indexing
			    driver.findElement(By.xpath("(//input)[3]")).sendKeys("selenium");
			    
			    //identify pswd TF using group indexing
			    driver.findElement(By.xpath("(//input)[4]")).sendKeys("abc123");
			    Thread.sleep(1000);
			    
			    //identify the login button and click on it
			    driver.findElement(By.xpath("//button")).click();
			    
			    Thread.sleep(3000);
			  		
			    //close the browser
			  	driver.quit();

	}

}
