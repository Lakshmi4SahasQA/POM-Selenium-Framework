package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.ConfigReader;

public class CartPage {
	public WebDriver driver;
	public CartPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}
	public void addcart() throws Exception
	{
		driver.findElement(By.id(ConfigReader.readelement("cart.add.id"))).click();
		
	}
	public void viewcart() throws Exception
	{
		
		WebElement cart = driver.findElement(By.cssSelector(ConfigReader.readelement("view.cart.css")));
		cart.click();
		
	}
	
	

}
