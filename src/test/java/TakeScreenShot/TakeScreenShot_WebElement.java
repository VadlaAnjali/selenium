package TakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreenShot_WebElement {

	public static void main(String[] args) throws IOException, InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an application 
		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(3000);
		//identify the web element of the flipkart.
		WebElement flipkart = driver.findElement(By.xpath("//img[@title='Flipkart']"));
		
		//TAKE the screenshot
		File src=flipkart.getScreenshotAs(OutputType.FILE);
		//create a new empty file.
		File drst=new File("./webele/flipkar.png");
		//copy the screenshot from src to dest
		FileUtils.copyFile(src, drst);
		
		driver.quit();

	}

}
