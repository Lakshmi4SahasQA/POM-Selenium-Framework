package org.saucedemo.testcase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class QADemo {
	WebDriver driver;
	@BeforeMethod
	public void Launch()
	{
		WebDriverManager.chromedriver();
		driver = new ChromeDriver();
		driver.get("https://demoqa.com/progress-bar");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		
	}
	@Test
	public void close()
	{
		//driver.close();
	}
	@AfterMethod
	public void HandlingTimeout()
	{
		WebElement start = driver.findElement(By.id("startStopButton"));
		start.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
		WebElement reset = driver.findElement(By.id("resetButton"));

		WebElement text = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("resetButton")));
		reset.click();
	}
	@Test
	public void ActionsClick()
	{
		
		
	}

}
