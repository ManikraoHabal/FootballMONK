package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AddToCartPage {

	WebDriver driver;
	
	public AddToCartPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	
	
	By lbl_TShirtHeaderNames=By.xpath("//ul[@class=\"woo-entry-inner clr\"]//child::h2");
	
	//By lbl_TshirtName=By.xpath("//a[contains(text(),'Argentina World Cup Home Kit 2026')]");
	
	//By btn_Size=By.xpath("//div[@data-attritute=\"pa_size\" and @data-select=\"m\"]");
	
	By btn_AddToCart=By.xpath("//button[@class=\"single_add_to_cart_button button alt\"]");
	
	By lbl_CartCount=By.xpath("//span[@class=\"elementor-button-icon-qty\"]");
	
	By btn_Cart=By.xpath("//i[@class=\"eicon-bag-medium\"]");
	
	
	
	
	
	
	
	public WebElement getProductName(String ProductName)
	{
		return driver.findElement(By.xpath("//a[contains(text(),'"+ProductName+"')]"));
	}
	
	public WebElement getProductSize(String size)
	{
		return driver.findElement(By.xpath("//div[@data-attritute=\"pa_size\" and @data-select='"+size.toLowerCase()+"']"));
	}
	
	public WebElement getAddToCart()
	{
		return driver.findElement(btn_AddToCart);
	}
	
	public WebElement getCartCount()
	{
		return driver.findElement(lbl_CartCount);
	}
	
	
}
