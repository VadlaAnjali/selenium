package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetTitleMethod {

	public static void main(String[] args) {
		// Launching the browser
		WebDriver driver = new ChromeDriver();
		//Navigating to an application
		driver.get("https://www.facebook.com/");
		//fetch the title
		//String titleofWebPage = driver.getTitle();
		//System.out.println(titleofWebPage);
		System.out.println(driver.getTitle());
    }

}

