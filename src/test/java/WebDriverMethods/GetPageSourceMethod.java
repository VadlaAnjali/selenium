package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetPageSourceMethod {

	public static void main(String[] args) {
		// Launching the browser
		WebDriver driver = new ChromeDriver();
		//Navigating the application
		driver.get("https://www.facebook.com/");
		//fetch the source code of the webpage
		System.out.println(driver.getPageSource());
	}

}
