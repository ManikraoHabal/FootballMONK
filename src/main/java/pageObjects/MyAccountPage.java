package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MyAccountPage {

	WebDriver driver;
	
	public MyAccountPage(WebDriver driver) {
		this.driver=driver;
	}
	
	//Locators
	By lbl_LogIn =By.xpath("//h2[text()=\"Login\"]");
	By txt_userName =By.xpath("//input[@id=\"username\"]");
	By txt_Password =By.xpath("//input[@id=\"password\"]");
	By btn_LogIn =By.xpath("//button[@name=\"login\"]");
 
	
	//Methods
	public WebElement getUsername()
	{
		return this.driver.findElement(this.txt_userName);
	}
	
	public WebElement getPassword()
	{
		return this.driver.findElement(this.txt_Password);
	}
	
	public WebElement getLoginBtn()
	{
		return this.driver.findElement(this.btn_LogIn);
	}
	
	public WebElement getLOGINlable()
	{
		return this.driver.findElement(this.lbl_LogIn);
	}

}
