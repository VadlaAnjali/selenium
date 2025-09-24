package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingValidationmethods {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize he window
		driver.manage().window().maximize();
		
		// Navigate to an application
		driver.get("https://www.flipkart.com/");
		
		//identify search TF
		WebElement searchTF = driver.findElement(By.name("q"));
		Thread.sleep(10000);
		//check whether search TF is displayed on the webpage
		if(searchTF.isDisplayed()) {
			searchTF.sendKeys("mobile");
		}else {
			System.out.println("Element is not displayed");
		}
		Thread.sleep(5000);
		//identify search button 
		//check whether the search btn is enabled if enabled click on it
		WebElement searchbtn = driver.findElement(By.xpath("//*[name()='svg'][@width=\"24\"]"));
		if(searchbtn.isEnabled()) {
			System.out.println("Searchbtn is enabled");
		}else {
			System.out.println("Searchbtn is not enabled");
		}
		
		Thread.sleep(5000);
		
		driver.get("https://demowebshop.tricentis.com/");
		//identify radiobtn
		//click on the radiokbtn
		//check whether the radiobtn is selected
		
		Thread.sleep(2000);
		WebElement radiobtn = driver.findElement(By.id("pollanswers-1"));
		radiobtn.click();
		if(radiobtn.isSelected()) {
			System.out.println("Radiobtn is selected");
		}else {
			System.out.println("Radiobtn is not selected");
		}
		
		//close the browser
		driver.quit();
		
		
	}

}
