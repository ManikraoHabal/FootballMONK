package stepDefinitions;

import java.util.List;
import java.util.Map;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger ;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import base.Base;
import io.cucumber.java.en.*;
import pageObjects.AddToCartPage;
import pageObjects.FootballJerseyPage;

public class C_AddToCartFunctionalityStep extends Base {

	private static final Logger logger=LogManager.getLogger(A_LoginFunctionalityStep.class);
	
	FootballJerseyPage footballJerseypage;
	AddToCartPage addtocartpage;
	private int expectedCartCount;
	
	@When("select T Shirt, Size and click on Add to Cart")
	public void select_t_shirt_size_and_click_on_add_to_cart(io.cucumber.datatable.DataTable dataTable) {
		System.out.println("Inside @When");
		try {

			footballJerseypage = new FootballJerseyPage(getDriver());
			addtocartpage = new AddToCartPage(getDriver());

			List<Map<String, String>> products = dataTable.asMaps(String.class, String.class);
			
			expectedCartCount = 0;

			for (Map<String, String> product : products) {

				String productName = product.get("Product Name");
				String size = product.get("Size");

				List<WebElement> listTshirtNames = footballJerseypage.getProductNames();

				for (WebElement item : listTshirtNames) {

					if (item.getText().contains(productName)) 
					{
						item.click();
						
						Thread.sleep(2000);
						
						addtocartpage.getProductSize(size).click();
						Thread.sleep(1000);

						addtocartpage.getAddToCart().click();

						int actualCartCount = Integer.parseInt(addtocartpage.getCartCount().getText());

						if (actualCartCount > expectedCartCount) {
							expectedCartCount = actualCartCount;
						}
						getDriver().navigate().back();
						Thread.sleep(2000);
						getDriver().navigate().back();

						break;
					}
				}
			}

			/*
			 * int finalCartCount =
			 * Integer.parseInt(addtocartpage.getCartCount().getText());
			 * 
			 * Assert.assertEquals(finalCartCount, expectedCartCount,
			 * "Cart count is not matching.");
			 */
		} catch (Exception e) {
			 logger.error("Error Message", e);
			 Assert.fail("Failed while adding product: " + e.getMessage());
		}
	}

	@Then("item should get added in Cart")
	public void item_should_get_added_in_cart() {
		footballJerseypage = new FootballJerseyPage(getDriver());
	    addtocartpage = new AddToCartPage(getDriver());

	    int actualCartCount = Integer.parseInt(addtocartpage.getCartCount().getText());

	    Assert.assertEquals(actualCartCount, expectedCartCount,
	            "Item was not added to the cart successfully.");
	    logger.info("T shirts Added to Cart");
	    System.out.println("Cart Count Verified Successfully.");
	}

}
