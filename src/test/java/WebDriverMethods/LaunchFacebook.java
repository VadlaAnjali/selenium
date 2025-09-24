package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchFacebook {
	
	public static void main(String[] args) {
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate the application
		driver.get("https://www.facebook.com/");
		
		//fetch the title an url
		String title = driver.getTitle();
		System.out.println(title);
		String Url = driver.getCurrentUrl();
		System.out.println(Url);
		
		//validate the Url and title
		if(title.contains("Facebook – log in or sign up"))
		{
			System.out.println("Testcase pass");
		}
		else
		{
			System.out.println("Testcase fail");
		}
		if(Url.contains("https://www.facebook.com/"))
		{
			System.out.println("Testcase pass");
		}
		else 
		{
			System.out.println("Testcase fail");
		}	
	} 
}
