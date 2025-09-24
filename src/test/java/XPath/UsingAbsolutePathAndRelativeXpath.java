package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsolutePathAndRelativeXpath {

	public static void main(String[] args) throws InterruptedException {
		        //Launch the browser
				WebDriver driver = new ChromeDriver();
						
				//maximize the window
				driver.manage().window().maximize();
						
				//navigate the application
				driver.get("file:///C:/Users/anjal/OneDrive/Desktop/SampleLoginWebpage.html");
				Thread.sleep(3000);
				
				//Identify username textfield by using absolute path
				driver.findElement(By.xpath("./html/body/input[1]")).sendKeys("Selenium");
				Thread.sleep(3000);
				
				//iDentify password textfield by using absolute path
				driver.findElement(By.xpath("./html/body/input[2]")).sendKeys("abc123");
				Thread.sleep(3000);
				
				//Identify forgotten password link by using relative path
				driver.findElement(By.xpath("//a")).click();
				Thread.sleep(3000);
				
				//close the browser
				driver.quit();

	}

}
