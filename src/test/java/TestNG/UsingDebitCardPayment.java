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

public class UsingDebitCardPayment {
	
	@Test
	public void test() throws IOException
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/data1.properties");
		Properties p=new Properties();
		p.load(fis);
		String browser =p.getProperty("browser");
		String url =p.getProperty("url");
		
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
		
		String cc = p.getProperty("cc");
		String expm =p.getProperty("expm");
		String expy =p.getProperty("expy");
		String name =p.getProperty("name");
		String cvv =p.getProperty("cvv");
		
		driver.get(url);
		driver.findElement(By.id("debitcard")).click();
		driver.findElement(By.id("cardno")).sendKeys(cc);
		driver.findElement(By.id("expm")).sendKeys(expm);
		driver.findElement(By.id("expy")).sendKeys(expy);
		driver.findElement(By.id("name")).sendKeys(name);
		driver.findElement(By.id("cvv")).sendKeys(cvv);
		
		Assert.assertEquals(cc,"4321432143214321");
		Assert.assertEquals(expm,"04");
		Assert.assertEquals(expy,"2028");
		Assert.assertEquals(name,"harsha");
		Assert.assertEquals(cvv,"345");
		
		driver.findElement(By.id("pay")).submit();
		
			
			
		}


		
	}





