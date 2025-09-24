package HandleAutoSuggetions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchAllTheSuggestions {

	public static void main(String[] args) {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an application
		driver.get("https://www.google.com/");
		
		//identify search and pass the text
		driver.findElement(By.name("q")).sendKeys("sel");
		
		List<WebElement> sugg = driver.findElements(By.xpath("//span[contains(text(),'sel')]"));
		for(WebElement ele:sugg)  
		{
			System.out.println(ele.getText());
		}
		
		driver.quit();
	}

}
