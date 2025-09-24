package Html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsolutePath {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
				
		//maximize the window
		driver.manage().window().maximize();
				
		//navigate the application
		driver.get("file:///C:/Users/anjal/OneDrive/Desktop/SampleLoginWebpage.html");
		Thread.sleep(3000);
		
		//Identify username textfield
		WebElement un = driver.findElement(By.xpath("./html/body/input[1]"));
		un.sendKeys("Selenium");
		Thread.sleep(3000);
		
		//iDentify password textfield
		WebElement pswd = driver.findElement(By.xpath("./html/body/input[2]"));
		pswd.sendKeys("abc123");
		
		//Identify forgotten password link
		driver.findElement(By.xpath("./html/body/a")).click();
		
		//close the browser
		driver.quit();
	}
}
