Feature: Add products to Vodafone eShop cart

  Scenario : Add 3 products to cart without checkout
    Given user open Vodafone eShop website
    When user logges in to the website
    And user adds products from the categories
    And user searches and adds product from the search bar
    Then open cart to check all three products are added successfully