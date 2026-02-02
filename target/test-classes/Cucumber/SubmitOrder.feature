@tag
Feature: Place order from ecommerce website

  Background:
    Given I land the ecomerce website

  @Regression
  Scenario Outline: Positive testing to place order
    Given login with <username> and <password>
    When i add <product> to cart
    And checkout <product> and submit the order
    Then "Thankyou for the order." is displayed on confirmation page

    Examples:
      | username              | password    | product         |
      | testemail12@gmail.com | Password123 | ADIDAS ORIGINAL |
