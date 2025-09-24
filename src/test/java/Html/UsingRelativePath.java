package Html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingRelativePath {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver = new ChromeDriver();
						
		//maximize the window
		driver.manage().window().maximize();
						
		//Navigate the application
		driver.get("file:///C:/Users/anjal/OneDrive/Desktop/SampleLoginWebpage.html");
			
		//Identify username textfield
		driver.findElement(By.xpath("//input[1]")).sendKeys("Selenium");
		Thread.sleep(3000);
			
	    //iDentify password textfield
		driver.findElement(By.xpath("//input[2]")).sendKeys("abc123");
		Thread.sleep(3000);
				
		//Identify forgotten password link
		driver.findElement(By.xpath("//a")).click();
		Thread.sleep(3000);
				
		//close the windows
		driver.quit();

	}
	

}
