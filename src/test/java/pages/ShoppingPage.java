package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.ConfigReader;

public class ShoppingPage {
	public WebDriver driver;
	public ShoppingPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}
	public void shopping() throws Exception
	{
		driver.findElement(By.id(ConfigReader.readelement("overview.finish.id"))).click();
	}
	public String ConfirmationText() throws Exception
	{
		return driver.findElement(By.xpath(ConfigReader.readelement("cart.title"))).getText();
	}

}
