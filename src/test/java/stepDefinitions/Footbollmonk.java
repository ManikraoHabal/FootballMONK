package stepDefinitions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Footbollmonk {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeOptions options =new ChromeOptions();
		
		//Different OPtions can be Used
		//options.addArguments("--incognito"); //used to open website in Incognito mode
		
		//options.addArguments("--disable-notifications"); //Disable Browser Notifications
		
		//options.addArguments("--headless=new"); //Runs Chrome without opening the browser window.
		//options.addArguments("--disable-infobars");
		//
		WebDriver driver=new ChromeDriver(options);
		
		
		List<WebElement> listofPrices=new ArrayList<WebElement>();
		
		
		By btn_UserProfile=By.xpath("//i[@class=\"fas fa-user\"]");
		
		
		
		By txt_UserName=By.xpath("//input[@id=\"username\"]");
		By txt_Password=By.xpath("//input[@id=\"password\"]");
		By btn_Login=By.xpath("//button[@name=\"login\"]");		
		
		By lbl_ProfileName=By.xpath("//div[@class=\"user-info\"]//p");
		
		By tab_Home=By.xpath("//ul[@id=\"menu-1-75b440f\"]//child::a[text()='Home']");
		By tab_FootballJerseys=By.xpath("//ul[@id=\"menu-1-75b440f\"]//child::a[text()='Football Jerseys']");
		
		By btn_AllJerseys=By.xpath("//button[text()=\"All Jerseys\"]");
		
		
		By lbl_FootballJerseyPage=By.xpath("//div[@class=\"elementor-widget-container\"]//child::h1");
		
		By lbl_CurrentPrises=By.xpath("//ins/span/bdi"); 
		
		
		By dwn_OrderBy=By.xpath("//select[@name=\"orderby\"]");
		
		
		
		//List of Items	
		By lbl_TShirtHeaderNames=By.xpath("//ul[@class=\"woo-entry-inner clr\"]//child::h2");
		
		By lbl_TshirtName=By.xpath("//a[contains(text(),'Argentina World Cup Home Kit 2026')]");
		
		By btn_Size=By.xpath("//div[@data-attritute=\"pa_size\" and @data-select=\"m\"]");
		
		By btn_AddToCart=By.xpath("//button[@class=\"single_add_to_cart_button button alt\"]");
		
		By lbl_Count=By.xpath("//span[@class=\"elementor-button-icon-qty\"]");
		
		/*
		 * public WebElement getTShirtSize(String size) { return driver.findElement(By.
		 * xpath("//div[@data-attritute=\"pa_size\" and @data-select='"+size+"']")); }
		 */
		
		By btn_Cart=By.xpath("//i[@class=\"eicon-bag-medium\"]");
		
		
		
		
		
		
		driver.get("https://footballmonk.in/");
		driver.manage().window().maximize();
		System.out.println("Performed");
		System.out.println(System.getProperty("user.dir"));
		
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//i[@class=\"fas fa-user\"]")).click();
		driver.findElement(btn_UserProfile).click();
		
		Thread.sleep(2000);
		
		//driver.findElement(By.xpath("//input[@id=\"username\"]")).sendKeys("habalmanikrao@gmail.com");
		driver.findElement(txt_UserName).sendKeys("habalmanikrao@gmail.com");
		Thread.sleep(2000);
		
		
		//driver.findElement(By.xpath("//input[@id=\"password\"]")).sendKeys("Manik@7411");
		driver.findElement(txt_Password).sendKeys("Manik@7411");
		Thread.sleep(2000);
		
		//driver.findElement(By.xpath("//button[@name=\"login\"]")).click();
		driver.findElement(btn_Login).click();
		
		
		//String userInfo=driver.findElement(By.xpath("//div[@class=\"user-info\"]//p")).getText();
		String userInfo=driver.findElement(lbl_ProfileName).getText();
		
		Assert.assertEquals("habalmanikrao", userInfo);
		System.out.println(userInfo);
			
		//driver.findElement(By.xpath("//ul[@id=\"menu-1-75b440f\"]//child::a[text()='Home']")).click();
		driver.findElement(tab_Home).click();
		
		Thread.sleep(2000);
		
		//WebElement  tab_footballHoursy= driver.findElement(By.xpath("//ul[@id=\"menu-1-75b440f\"]//child::a[text()='Football Jerseys']"));
		
		WebElement  tab_footballHoursy= driver.findElement(tab_FootballJerseys);
		
		Actions action=new Actions(driver);
		action.doubleClick(tab_footballHoursy).build().perform();
		
		Thread.sleep(3000);
		
		String pageTitle=driver.findElement(lbl_FootballJerseyPage).getText();
		Assert.assertEquals(pageTitle, "Football Jersey - Club Jerseys");
		System.out.println(pageTitle);
		
		Thread.sleep(2000);
		
		driver.findElement(btn_AllJerseys).click();
		
		//driver.findElement(dwn_OrderBy)
		
		
		//driver.findElement(By.xpath("//ul[@id=\"menu-1-75b440f\"]//child::a[text()='Football Jerseys']")).click();
		
		
		//Selecting the Values from OrderBy Dropdown
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement orderByValue=wait.until(ExpectedConditions.visibilityOfElementLocated(dwn_OrderBy));
		
		String[] list= {"Sort by price: high to low","Sort by price: low to high"};
		
		for(int i=0;i<=list.length-1;i++)
		{
			Select select=new Select(orderByValue);	
			String value=list[i];
			select.selectByVisibleText(value);
			
			Thread.sleep(3000);
			
			listofPrices=driver.findElements(lbl_CurrentPrises);
			
			System.out.println(listofPrices.size());
			System.out.println(value);
			
			List<Integer> actualPrices=new ArrayList<Integer>();
			
			for(WebElement price:listofPrices)
			{
				String val=price.getText().replace("₹", "").replace(",", "").replace(".00", "").trim();
				actualPrices.add(Integer.parseInt(val));
			}
			
			List<Integer> expectedPrices=new ArrayList<Integer>(actualPrices);
			
			
			if(value.equals("Sort by price: low to high"))
			{
				Collections.sort(expectedPrices);
			}
			else
			{
				Collections.sort(expectedPrices, Collections.reverseOrder());
			}
			
			System.out.println(actualPrices.toString());
			System.out.println(expectedPrices.toString());
			
			//Assert.assertEquals(actualPrices, expectedPrices,"Pricess are not Sorted Correctetly");
			
		}
		
		
		
		
		
		String tShirtNames[]= {"Argentina World Cup Home Kit 2026","Portugal World Cup 2026 Away Ronaldo Jersey"};
		
		
		int count=0;
		
		for(int i=0;i<=tShirtNames.length-1;i++)
		{
			List<WebElement> list_TshirtNames=driver.findElements(lbl_TShirtHeaderNames);
			
			for(WebElement name:list_TshirtNames)
			{
				String tName=name.getText();
				
				if(tName.contains(tShirtNames[i]))
				{
					name.click();
					Thread.sleep(2000);
					driver.findElement(btn_Size).click();
					Thread.sleep(1000);
					
					driver.findElement(btn_AddToCart).click();
					
					int cartcount =Integer.parseInt(driver.findElement(lbl_Count).getText());
					if (cartcount>count) {
						count=cartcount;
					}
					driver.navigate().back();
					driver.navigate().back();
					break;
				}
			}
		}
		
		Thread.sleep(3000);
		
	//	driver.findElement(btn_Cart).click();
	
		int cartcount =Integer.parseInt(driver.findElement(lbl_Count).getText());
		if(count==cartcount)
		{
			System.out.println("Added to cart");
		}
		
		
		
		
		
		
	}
	
}
