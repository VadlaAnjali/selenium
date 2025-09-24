package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetMethod {

	public static void main(String[] args) {
		// Launching the Browser
        WebDriver driver = new ChromeDriver();
        //navigating to an application
        driver.get("https://www.facebook.com/");
	}

}
