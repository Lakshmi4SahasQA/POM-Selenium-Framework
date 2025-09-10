package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.ConfigReader;

public class Loginpage {
	public WebDriver driver;
	
	public Loginpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
	}
	public void username(String user) throws Exception
	{
		driver.findElement(By.id(ConfigReader.readelement("login.username.id"))).sendKeys("standard_user");
		
	}
	public void password(String pass) throws Exception
	{
		driver.findElement(By.cssSelector(ConfigReader.readelement("login.password.css"))).sendKeys("secret_sauce");
	}
	public void login() throws Exception {
		
		driver.findElement(By.xpath(ConfigReader.readelement("login.button.xpath"))).click();
	}
	}
	
	


