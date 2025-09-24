package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WritebackToPropertyFile {

	public static void main(String[] args) throws IOException {
		//convert physicalfile to java obj
		FileInputStream fis = new FileInputStream("./src/test/resources/data.properties");
				
		//create obj of properties
		Properties p = new Properties();
				
		//load the data from java obj to prop obj
		p.load(fis);
				
		//step:4 enter the data to properties obj
		p.put("subject", "selenium");
		
		//convert propeties obj to physical file
		FileOutputStream fos = new FileOutputStream("./src/test/resources/data.properties");
		
		//save the property file
		p.store(fos, "updated");

	}

}
