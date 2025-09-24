package QTalk;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoApps {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demoapps.qspiders.com/ui/?scenario=1");
		Thread.sleep(10000);
		
		driver.findElement(By.xpath("//section[text()='Radio Button']")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//input[@value=\"Upi\"]")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//input[@value=\"office\"]")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//button[text()='Continue']")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//section[text()='Check Box']")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.id("domain_a")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.id("mode_b")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.id("mode_f")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.id("mode_g")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//section[text()='Toggle']")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//input[@id=\"tog\"]/..")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//button[text()='Place Order']")).click();
		Thread.sleep(4000);
		
		driver.quit();	
	}
}
		
