package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FootballJerseyPage {

	WebDriver driver;
	public FootballJerseyPage(WebDriver driver) {
		this.driver=driver;
	}
	
	//Locators 
	
	By lbl_Heading=By.xpath("//h1[contains(@class,\"elementor-heading\")]");
	
	By btn_AllJerseys=By.xpath("//button[text()=\"All Jerseys\"]");
	By lbl_FootballJerseyPage=By.xpath("//div[@class=\"elementor-widget-container\"]//child::h1");
	By lbl_CurrentPrises=By.xpath("//ins/span/bdi"); 
	By dwn_OrderBy=By.xpath("//select[@name=\"orderby\"]");
	
	By lbl_JerseysNames=By.xpath("//ul[@class=\"woo-entry-inner clr\"]//child::h2");
	
	
	public List<WebElement> getProductNames()
	{
		return driver.findElements(lbl_JerseysNames);
	}
	
	public WebElement getHeadingText()
	{
		return this.driver.findElement(this.lbl_Heading);
	}
	
	public WebElement getAllJerseysBtn()
	{
		return this.driver.findElement(this.btn_AllJerseys);
	}
	
	public WebElement getFootBallJerseysPageName()
	{
		return this.driver.findElement(this.lbl_FootballJerseyPage);
	}
	
	public	List<WebElement> getCurrentPricesValue()
	{
		return  this.driver.findElements(this.lbl_CurrentPrises);
	}
	
	public WebElement getOrderByDropDown()
	{
		return this.driver.findElement(this.dwn_OrderBy);
	}
	
	public WebElement getProductName(String ProductName)
	{
		return driver.findElement(By.xpath("//a[contains(text(),'"+ProductName+"')]"));
	}
}
