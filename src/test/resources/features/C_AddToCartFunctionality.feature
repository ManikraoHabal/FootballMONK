@addtoCart
Feature: Add To Cart Test

  Background:
    Given User is on Home Page
    When Click on Profile
    Given User is on Login Page
    When Enters Username "habalmanikrao@gmail.com" and password "Manik@7411"
    And Click on Login Button
    
  Scenario: Add To Cart Functionality
  	Given user is on Football Jersey - Club Jerseys Page
    When select T Shirt, Size and click on Add to Cart 
    	|Size|Product Name								   |
    	|M	 |Argentina World Cup Home Kit 2026		   |
    	|L   |Portugal World Cup 2026 Away Ronaldo Jersey| 
    Then item should get added in Cart 
    
    