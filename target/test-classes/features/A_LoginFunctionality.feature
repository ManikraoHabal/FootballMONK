@login
Feature: Login Funcctionality 

	Background:
		Given User is on Home Page
		When Click on Profile 
		 
	Scenario: Login Test
		Given User is on Login Page
		When  Enters Username "habalmanikrao@gmail.com" and password "Manik@7411"
		And Click on Login Button
		Then Login Successfull and User details should display
