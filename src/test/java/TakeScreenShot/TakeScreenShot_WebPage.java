package TakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class TakeScreenShot_WebPage {

	public static void main(String[] args) throws IOException, InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an application
		driver.get("https://www.swiggy.com/restaurants");
		
		Thread.sleep(3000);
		
		//1.downcast the take screenshot<<i>> with web driver reference variable
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		//2.take the screenshot and store it in the temp file.
		File src=ts.getScreenshotAs(OutputType.FILE);
		
		//3.create a new empty file
		File dest=new File("./Scrshot/Swiggy.png");
		
		//4.copy the screenshot from src to dest
		//FileHandler.copy(src, dest);
		FileUtils.copyFile(src, dest);
		
		//close the browser
		driver.quit();
		

	}

}