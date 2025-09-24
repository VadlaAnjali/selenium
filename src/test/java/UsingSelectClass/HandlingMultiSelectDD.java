package UsingSelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingMultiSelectDD {

	public static void main(String[] args) {
		// launch the browser
		WebDriver driver = new ChromeDriver();
				
		//maximize the window
		driver.manage().window().maximize();
				
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an application
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
				
		//identify dropdown and click on it
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		
		//identify multiselect and click on it
		driver.findElement(By.xpath("//a[text()='Multi Select']")).click();
		
		//identify  
		WebElement multi_select = driver.findElement(By.id("select-multiple-native"));
		
		//create obj of select class
		Select s = new Select(multi_select);
		
		//select options with index
		s.selectByIndex(6);
				
		//select options by value
		s.selectByValue("Mens Cotton Jacket");  
		
		//select options by text
		s.selectByVisibleText("DANVOUY Womens T Shi...");
		
		//fetch all the options
		List<WebElement> options = s.getOptions();
	    for(WebElement ele:options)
	    {
	    	System.out.println("all options:" +ele.getText());
	    }
	    
	  //fetch all the selected options
	   List<WebElement> list = s.getAllSelectedOptions();
	   for(WebElement ele:list)
	   {
	       System.out.println("all selected options : " + ele.getText());
	   }
	   
	   //fetch the first selected options
	   System.out.println("first selected options : "+s.getFirstSelectedOption().getText());
	   
	    //deselect the options
//	    s.deselectByIndex(6);
//	    s.deselectByValue("Mens Cotton Jacket");
//	    s.deselectByVisibleText("DANVOUY Womens T Shi...");
	    s.deselectAll();
	    
	   //check whether the dd is multi select dd
	  System.out.println(s.isMultiple());
	   
	   //close the browser
	   driver.quit();
				

	}

}
