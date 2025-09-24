package Sychronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsingExplicitlyWait {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.shoppersstack.com/");
		
		//implicitlywait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebElement login = driver.findElement(By.id("loginBtn"));
		
		//Explicitlywait 
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(login));
		login.click();
		
		wait.until(ExpectedConditions.titleContains("ShoppersStack | Login"));
		System.out.println("Got the Title");
		
		driver.findElement(By.id("Email")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("abc123");
		
		WebElement login1 = driver.findElement(By.id("Login"));
		wait.until(ExpectedConditions.elementToBeClickable(login1));
		login1.click();
		Thread.sleep(3000);
		//close the browser
		driver.quit();

	}
	

}
