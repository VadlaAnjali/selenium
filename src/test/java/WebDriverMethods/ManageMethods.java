package WebDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ManageMethods {
	public static void main(String[] args) {
		// Launching the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		//driver.manage().window().maximize();
		
		//navigating the window
		driver.get("https://www.facebook.com/");
		
		//Minimize the window
		//driver.manage().window().minimize();
		
		//full screen the window
		//driver.manage().window().fullscreen();
	    
		//fetching the size of the window
		//Dimension d = driver.manage().window().getSize();
		//System.out.println("Dimension:" + d);
		//System.out.println("Dimension:" + d.getHeight());
		//System.out.println("Dimension:" + d.getWidth());
		
		//fetching the position of the window
		//Point p= driver.manage().window().getPosition();
		//System.out.println("Position:" + p);
		//System.out.println("X:" + p.getX());
		//System.out.println("Y:" +p.getY());
		
		//set size of the window
		Dimension d = new Dimension(200,700);
		driver.manage().window().setSize(d);
		System.out.println("Dimension:" + d.getHeight());
		System.out.println("Dimension:" + d.getWidth());
	
		
		//set position of the window
		Point p = new Point(40,40);
		driver.manage().window().setPosition(p);
		System.out.println("X:" + p.getX());
		System.out.println("Y:" +p.getY());  
	}
}
