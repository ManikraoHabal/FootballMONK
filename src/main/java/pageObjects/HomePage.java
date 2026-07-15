package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {
	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}

	//Locators
	
	By btn_Profile=By.xpath("//i[@class=\"fas fa-user\"]"); 
	By lbl_UserInfo=By.xpath("//div[@class=\"user-info\"]/p");
	By tb_Home= By.xpath("//a[text()=\"Home\"]");

	By tab_FootballJerseys=By.xpath("//ul[@id=\"menu-1-75b440f\"]//child::a[text()='Football Jerseys']");
	
	
	public WebElement getProfilebtn()
	{
		return this.driver.findElement(this.btn_Profile);
	}

	public WebElement getProfileInfo()
	{
		return this.driver.findElement(this.lbl_UserInfo);
	}
	
	public WebElement getHomeTab()
	{
		return this.driver.findElement(this.tb_Home); 
	}
	
	public WebElement getFootballJerseysTab()
	{
		return this.driver.findElement(this.tab_FootballJerseys);
	}
	
	
	
	
	
	
	
	
	
	
}
