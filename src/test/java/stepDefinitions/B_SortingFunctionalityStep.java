package stepDefinitions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.FootballJerseyPage;
import pageObjects.HomePage;

public class B_SortingFunctionalityStep extends Base {

	private static final Logger logger = LogManager.getLogger(A_LoginFunctionalityStep.class);
	WebDriver driver = getDriver();
	Actions action;
	HomePage homePage;
	FootballJerseyPage footballJerseyPape;
	String inputRange;
	WebElement orderBy;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	List<WebElement> lst_JerseyPrices = new ArrayList<WebElement>();

	String orderByVal;

	@Given("user is on Football Jersey - Club Jerseys Page")
	public void user_is_on_football_jersey_club_jerseys_page() {
		try {
			homePage = new HomePage(driver);

			homePage.getHomeTab().click();
			Thread.sleep(2000);

			action = new Actions(driver);

			action.doubleClick(homePage.getFootballJerseysTab()).build().perform();
			Thread.sleep(2000);
			footballJerseyPape = new FootballJerseyPage(driver);

			String heading = footballJerseyPape.getFootBallJerseysPageName().getText();
			System.out.println("Heading is: " + heading);

			Assert.assertEquals("Football Jersey - Club Jerseys", heading);
			logger.info(heading + "Displayed");
		} catch (Exception e) {
			System.out.println(e.getMessage());
			logger.error("Error Message is:" + e.getMessage());
		}
	}

	@When("select order by option as {string}")
	public void select_order_by_option_as(String oderByValue) throws InterruptedException {
		try {
			orderByVal = oderByValue;

			footballJerseyPape = new FootballJerseyPage(driver);

			footballJerseyPape.getAllJerseysBtn().click();

			Thread.sleep(5000);

			// WebElement orderByDwn= footballJerseyPape.getOrderByDropDown();
			// orderBy=wait.until(ExpectedConditions.visibilityOfElementLocated(orderByDwn));

			orderBy = footballJerseyPape.getOrderByDropDown();

			Select select = new Select(orderBy);
			System.out.println("oderByValue :" + orderByVal);

			select.selectByVisibleText(orderByVal);

			logger.info("Selected Order By as :" + orderByVal);

			// lst_JerseyPrices=new ArrayList<WebElement>();
			Thread.sleep(2000);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			logger.info("Error Message is : " + e.getMessage());
		}

	}

	@Then("Products should load based on selected sort option")
	public void products_should_load_based_on_selected_sort_option() {
		try {
			lst_JerseyPrices = footballJerseyPape.getCurrentPricesValue();
			System.out.println("Size of List:" + lst_JerseyPrices.size());

			List<Integer> actualPrices = new ArrayList<Integer>();

			for (WebElement price : lst_JerseyPrices) {
				String val = price.getText().replace("₹", "").replace(",", "").replace(".00", "").trim();
				actualPrices.add(Integer.parseInt(val));
			}

			List<Integer> expectedPrices = new ArrayList<Integer>(actualPrices);

			if (orderByVal.equals("Sort by price: low to high")) {
				Collections.sort(expectedPrices);
			} else {
				Collections.sort(expectedPrices, Collections.reverseOrder());
			}

			System.out.println("Actual Prices List : "+actualPrices.toString());
			System.out.println("Expected Prices List : "+expectedPrices.toString());
			
			Assert.assertEquals(actualPrices, expectedPrices);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			logger.info("Error Message is:" + e.getMessage());

		}

	}

}
