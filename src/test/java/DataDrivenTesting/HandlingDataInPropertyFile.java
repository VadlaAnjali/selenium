package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class HandlingDataInPropertyFile {

	public static void main(String[] args) throws IOException {
		//step:1 convert physicalfile to java obj
		FileInputStream fis = new FileInputStream("./src/test/resources/data.properties");
		
		//step:2 create obj of properties
		Properties prop = new Properties();
		
		//step:3 load the data from java obj to prop obj
		prop.load(fis);
		
		//step:4 fetch the data from prop obj using key
		String data = prop.getProperty("url");
		System.out.println(data);
		
		String data1 = prop.getProperty("browser");
		System.out.println(data1);
		
		String data2 = prop.getProperty("username");
		System.out.println(data2);
		
		String data3 = prop.getProperty("password");
		System.out.println(data3);
		
		String data4 = prop.getProperty("timeouts");
		System.out.println(data4);
		
	}

}
