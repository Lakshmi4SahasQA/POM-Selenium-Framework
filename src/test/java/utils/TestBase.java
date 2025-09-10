package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TestBase {
	public WebDriver driver;
	
	@BeforeMethod
	public void Launch() throws Exception
	{
		if(ConfigReader.readconfig("browser").equalsIgnoreCase("chrome"))
		{
		driver = new ChromeDriver();
		}
		else if(ConfigReader.readconfig("browser").equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();

		}
		driver.get(ConfigReader.readconfig("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		

	}
	@AfterMethod
	public void close()
	{
		//driver.quit();
	}

}
