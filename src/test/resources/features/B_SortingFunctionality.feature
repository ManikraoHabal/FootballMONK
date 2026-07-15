@sortby
Feature: Sorting Functionality Test

  Background:
    Given User is on Home Page
    When Click on Profile
    Given User is on Login Page
    When Enters Username "habalmanikrao@gmail.com" and password "Manik@7411"
    And Click on Login Button

  Scenario Outline: Sorting Test
    Given user is on Football Jersey - Club Jerseys Page
    When select order by option as <order by>
    Then Products should load based on selected sort option

    Examples:
      | order by                     |
      | "Sort by price: low to high" |
      | "Sort by price: high to low" |
