package org.saucedemo.testcase;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SauceDemo {
	@Test
	public void LaunchDemo()
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		WebElement username = driver.findElement(By.id("user-name"));
		username.sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		WebElement login = driver.findElement(By.cssSelector("[type = 'submit']"));
		login.click();
		WebElement cart = driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"));
		cart.click();

		WebElement check = driver.findElement(By.xpath("//a[@class='shopping_cart_link']"));
		check.click();
		String actual = driver.getTitle();
		AssertJUnit.assertEquals(actual, "SwagLabs");
		System.out.println(System.getProperty("webdriver.edge.driver"));





		
		
	}

}
