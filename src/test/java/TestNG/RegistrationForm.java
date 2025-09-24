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

public class RegistrationForm {
	
	@Test
	public void test() throws IOException
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/data1.properties");
		Properties p=new Properties();
		p.load(fis);
		String browser =p.getProperty("browser");
		String url =p.getProperty("url");
		String un = p.getProperty("un");
		String pswd =p.getProperty("pswd");
		
		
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
		driver.findElement(By.id("username")).sendKeys(un);
		driver.findElement(By.id("password")).sendKeys(pswd);
		
		Assert.assertEquals(un, "manual");
		Assert.assertEquals(pswd, "swigy23");
		
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		Assert.assertTrue(driver.getTitle().equalsIgnoreCase("dashboard"));
		
		
		driver.quit();
		
			
		}


		
}




