package HandlingWindows;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingNewWindowAndTab {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.swiggy.com/restaurants");
				
		Thread.sleep(3000);
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		
		Thread.sleep(3000);
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		Thread.sleep(3000);
		
		driver.quit();

	}

}
