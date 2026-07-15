package stepDefinitions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.Base;
import io.cucumber.java.en.*;
import pageObjects.HomePage;
import pageObjects.MyAccountPage;

public class A_LoginFunctionalityStep extends Base{
	
	private static final Logger logger=LogManager.getLogger(A_LoginFunctionalityStep.class);
 	WebDriver driver=getDriver();
 	HomePage homePage;
	MyAccountPage myAccPage;
 	
 	
	@Given("User is on Home Page")
	public void user_is_on_home_page() {
		try {
			Thread.sleep(2000);
			logger.info("Reached Method");
			driver.get(getUrl());
			Thread.sleep(2000);
			logger.info("Laucnged Url");
			driver.manage().window().maximize();
			logger.info("Window Maximized");
			
		}catch (Exception ex) {
			System.out.println(ex.getMessage());
			logger.error("Exception occurred:" + ex.getMessage());
		}
	}

	@When("Click on Profile")
	public void click_on_profile() {
		try {
			homePage=new HomePage(driver);
			homePage.getProfilebtn().click();
			logger.info("Clicked on Profile");
		}catch (Exception e) {
			System.out.println(e.getMessage());
			logger.error("Exception Occured: "+e.getMessage());
		}
	}

	@Given("User is on Login Page")
	public void user_is_on_login_page() {
		myAccPage=new MyAccountPage(driver);
		
		boolean status=myAccPage.getLOGINlable().isDisplayed();
		Assert.assertEquals(true, status);
		logger.info("User is on Login Page");
	}

	@When("Enters Username {string} and password {string}")
	public void enters_username_and_password(String username, String password) {
		try {
			myAccPage=new MyAccountPage(driver);
			myAccPage.getUsername().sendKeys(username);
			myAccPage.getPassword().sendKeys(password);
			logger.info("Enter UserName as "+username+"and Password as "+password);
			
		}catch (Exception e) {
			System.out.println(e.getMessage());
			logger.error("Exception Occured: "+ e.getMessage());
		}
	}

	@When("Click on Login Button")
	public void click_on_login_button() {
		try {
			myAccPage=new MyAccountPage(driver);
			myAccPage.getLoginBtn().click();
			logger.info("Clicked on Login Button");
		}catch (Exception e) {
			System.out.println(e.getMessage());
			logger.error(e.getMessage());
		}
	}

	@Then("Login Successfull and User details should display")
	public void login_successfull_and_user_details_should_display() {
		try {
			homePage=new HomePage(driver);
			String name= homePage.getProfileInfo().getText();
			Assert.assertEquals("habalmanikrao", name);
			logger.info("Login Successfull");
		}catch (Exception e) {
			System.out.println(e.getMessage());
			logger.error("Exception Occured:" + e.getMessage());
		}
	}
}
