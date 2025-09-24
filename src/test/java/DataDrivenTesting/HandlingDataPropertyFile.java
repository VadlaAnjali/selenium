package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDataPropertyFile {

	public static void main(String[] args) throws IOException, InterruptedException {
		//step:1 convert physicalfile to java obj
		FileInputStream fis = new FileInputStream("./src/test/resources/data1.properties");
				
		//step:2 create obj of properties
		Properties prop = new Properties();
				
		//step:3 load the data from java obj to prop obj
		prop.load(fis);
				
		//step:4 fetch the data from prop obj using key
		String data = prop.getProperty("url");
		System.out.println(data);
		String data1 = prop.getProperty("username");
		System.out.println(data1);
		String data2 = prop.getProperty("password");
		System.out.println(data2);
		
		WebDriver driver = new ChromeDriver();
		driver.get(data);
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(3000);
		
		driver.findElement(By.id("email")).sendKeys(data1);
		Thread.sleep(3000);
		driver.findElement(By.id("pass")).sendKeys(data2);
		Thread.sleep(3000);
		WebElement login = driver.findElement(By.name("login"));
		login.click();
		Thread.sleep(3000);
		
		driver.quit();
		
				

	}

}
