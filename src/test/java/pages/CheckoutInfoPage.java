package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.ConfigReader;

public class CheckoutInfoPage {
	public WebDriver driver;
	public CheckoutInfoPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}
	public void Info() throws Exception
	{
		driver.findElement(By.id(ConfigReader.readelement("checkout.cart.id"))).click();
		driver.findElement(By.id(ConfigReader.readelement("checkoutinfo.fname.id"))).sendKeys("Lakshmi");
		driver.findElement(By.xpath(ConfigReader.readelement("checkoutinfo.lname.xpath"))).sendKeys("G");
		driver.findElement(By.id(ConfigReader.readelement("checkoutinfo.zip.id"))).sendKeys("78613");
		driver.findElement(By.xpath(ConfigReader.readelement("checkout.info.continue.xpath"))).click();
		
	}

}
