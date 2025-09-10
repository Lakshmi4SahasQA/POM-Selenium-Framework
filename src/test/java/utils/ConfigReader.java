package utils;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	public static String readconfig(String key) throws Exception
	{
		FileReader fr = new FileReader("/Users/vijayshankar/Desktop/MyFirst/Selenium/src/main/resources/TestData/config.properties");
		Properties pr = new Properties();
		pr.load(fr);
		return pr.getProperty(key).toString();
		
	}
	public static String readelement(String key) throws Exception
	{
		FileReader fr = new FileReader("/Users/vijayshankar/Desktop/MyFirst/Selenium/src/main/resources/TestData/element.properties");
		Properties pr = new Properties();
		pr.load(fr);
		return pr.getProperty(key).toString();

	}

}
