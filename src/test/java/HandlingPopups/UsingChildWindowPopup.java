package HandlingPopups;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class UsingChildWindowPopup {

	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				
		//navigate to an application
		driver.get("https://www.flipkart.com/");
				
		//identify search TF and enter mobile and click on enter
		driver.findElement(By.name("q")).sendKeys("mobile"+Keys.ENTER);
		Thread.sleep(3000);
		
				
		//fetching the parent window id
		String pwid=driver.getWindowHandle();
				
		//click on the product name link
		driver.findElement(By.xpath("//div[text()='IQOO Z10X 5G (Ultramarine, 128 GB)']")).click();
		Thread.sleep(3000);
				
		//fetching all the window ids
		Set<String> wids = driver.getWindowHandles();
		
		//iterate all the window ids
		for(String s:wids) {
					
		//switch to window 
		driver.switchTo().window(s);
					
		//write the condition to stop the driver control and perform the action
		if(driver.getTitle().contains("IQOO Z10X 5G (Ultramarine, 128 GB)")) {
						
		//click on add to cart button
		driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
	    Thread.sleep(3000);
		     }
        }
				
		//switch to parent window
		driver.switchTo().window(pwid);
		Thread.sleep(3000);
				
		//fetch the parent window title
		System.out.println("parent window title:"+driver.getTitle());
				
		//close the browser
		driver.quit();
	}

}


