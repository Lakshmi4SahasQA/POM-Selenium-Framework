package org.saucedemo.testcase;

import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Firefox {
	WebDriver driver;
	

	@BeforeMethod
	public void Launch()
	{
		WebDriverManager.firefoxdriver();
		driver = new FirefoxDriver();
		
			
	}
	@AfterMethod
	public void Close()
	{
		driver.close();
	}
	@Test
	public void SignupCheck()
	{
		driver.get("https://www.facebook.com");

		driver.findElement(By.cssSelector("a[data-testid='open-registration-form-button']")).click();
		WebElement fname = driver.findElement(By.name("firstname"));
		fname.clear();
		fname.sendKeys("Lakshmi");
		WebElement lname = driver.findElement(By.name("lastname"));
		lname.sendKeys("Ganesan");
		WebElement date = driver.findElement(By.id("year"));
		date.sendKeys("1999");
		driver.findElement(By.id("sex")).click();
		WebElement mobile = driver.findElement(By.name("reg_email__"));
		mobile.sendKeys("+919944416168");
		driver.findElement(By.id("password_step_input")).sendKeys("mymummaissocheeky@123!");
		driver.findElement(By.name("websubmit")).click();
		
		
		
		
				
		
	}
	

}
