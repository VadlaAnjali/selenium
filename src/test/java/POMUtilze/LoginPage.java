package POMUtilze;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PomUtilize.LoginPomPage;

public class LoginPage {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		
		LoginPomPage l=new LoginPomPage(driver);
		l.getNameTF().sendKeys("selenium");
		Thread.sleep(3000);
		
		driver.navigate().refresh();
		Thread.sleep(3000);
		l.getNameTF().sendKeys("selenium");
		l.getPasswordTF().sendKeys("abc123");
		Thread.sleep(3000);
		l.getEmailTF().sendKeys("abc@123");
		Thread.sleep(3000);
		l.getRegisterBtn().click();
		Thread.sleep(3000);
		driver.quit();
	}

}

