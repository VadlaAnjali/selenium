package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCurrentUrlMethod {

	public static void main(String[] args) {
		//Launching the browseer
		WebDriver driver = new ChromeDriver();
		//Naviagting to an application
		driver.get("https://www.facebook.com/");
		//fetching the url of the webpage
		String Url = driver.getCurrentUrl();
		System.out.println(Url);
		System.out.println(driver.getCurrentUrl());

	}

}
