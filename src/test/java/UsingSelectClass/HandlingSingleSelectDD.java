package UsingSelectClass;


import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingSingleSelectDD {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an application
		driver.get("https://www.amazon.in/");
		
		//identify dropdown
		WebElement dd = driver.findElement(By.id("searchDropdownBox"));
		
		//create obj of select class
		Select s= new Select(dd);
		
		//select options with index
		s.selectByIndex(9);
		
		Thread.sleep(2000);
		
		//select options by value
		s.selectByValue("search-alias=watches");
		Thread.sleep(2000);
		
		//select options by text
		s.selectByVisibleText("Video Games");
		Thread.sleep(2000);
		
		//fetch all the options
		List<WebElement> options = s.getOptions();
	    for(WebElement ele:options)
	    {
	    	System.out.println(ele.getText());
	    }
	    
	    //fetch all the selected options
	    List<WebElement> list = s.getAllSelectedOptions();
	    for(WebElement ele:list)
	    {
	    	System.out.println(ele.getText());
	    }
	    
	    //fetch the first selected options
	    System.out.println(s.getFirstSelectedOption().getText());
	    
	    //check whether the dd is multi select dd
	    System.out.println(s.isMultiple());
	    
		//identify add button and click on it   
	    driver.findElement(By.xpath("//button[text()='Add']")).click();
	    
	   //close the browser
		driver.quit();
	}
}


