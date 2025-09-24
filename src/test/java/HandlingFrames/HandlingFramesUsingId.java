package HandlingFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFramesUsingId {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an application
		driver.get("https://www.zomato.com/Restaurents/reviews");
		Thread.sleep(3000);
		
		//identify login link
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(3000);
		
		//switch the driver control to the frame
		driver.switchTo().frame("auth-login-ui");
		Thread.sleep(3000);
		
		//identify phno TF
		driver.findElement(By.xpath("//input[@type=\"number\"]")).sendKeys("987654321");
		Thread.sleep(3000);
		
		//identify quit icon
		driver.findElement(By.xpath("//h2[text()='Login']/following-sibling::i")).click();
		Thread.sleep(3000);
		
		//switch the driver control to main webpage
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		
		//print review text
		WebElement review = driver.findElement(By.xpath("//h1"));
		System.out.println(review.getText());
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
	}

}
