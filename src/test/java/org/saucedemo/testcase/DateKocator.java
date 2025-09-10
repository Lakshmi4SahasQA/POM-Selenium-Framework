package org.saucedemo.testcase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DateKocator {
	WebDriver driver;
	@BeforeMethod
	public void launch()
	
	{
		WebDriverManager.chromedriver();
		driver = new ChromeDriver();
		driver.get("https://demoqa.com/date-picker");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(700));
	}
	@AfterMethod
	public void Close()
	{
		//driver.close();
	}

	@Test
	public void Locator()
	{
		WebElement locate = driver.findElement(By.id("datePickerMonthYearInput"));
	    locate.click();
		WebElement MonthDropDown = driver.findElement(By.className("react-datepicker__month-select"));
		MonthDropDown.click();
		Select month = new Select(MonthDropDown);
		month.selectByIndex(2);
		WebElement Yeardropdown = driver.findElement(By.className("react-datepicker__year-select"));
		Select year = new Select(Yeardropdown);
		year.selectByValue("1993");
		
		WebElement datepick = driver.findElement(By.cssSelector("[aria-label='Choose Friday, March 19th, 1993']"));
		datepick.click();
		//WebElement dateandtime = driver.findElement(By.id("dateAndTimePickerInput"));
	    //dateandtime.sendKeys("September 15, 2004 12:00 PM");
	    //WebElement time = driver.findElement(By.xpath("//li[contains(text()='12:00')]"));
	    //WebElement element = driver.findElement(By.cssSelector("div.header-text.header-right"));
	    WebElement address = driver.findElement(By.id("permanentAddress"));
	    address.sendKeys("No.10,Cedar Park,Texas,78613");

		
		
		
	}

}
