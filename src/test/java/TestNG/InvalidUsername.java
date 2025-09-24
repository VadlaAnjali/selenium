package TestNG;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidUsername {
	
	@Test
	public void test() throws IOException
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/data1.properties");
		Properties p=new Properties();
		p.load(fis);
		String browser =p.getProperty("browser");
		String url =p.getProperty("url");
		String email = p.getProperty("email");
		String password =p.getProperty("password");
		
		
		WebDriver driver = null;
		if(browser.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if (browser.equals("edge"))
		{
			driver= new EdgeDriver();
		}
		else {
			driver=new FirefoxDriver();
		}
		driver.get(url);
		driver.findElement(By.id("email")).sendKeys(email);
		driver.findElement(By.id("pass")).sendKeys(password);
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		
		Assert.assertEquals(email, "example0@gmail.com");
		Assert.assertEquals(password, "abc@123");
		driver.quit();
		
	}
}




