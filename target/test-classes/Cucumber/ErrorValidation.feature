@tag
Feature: Error validation Test

  Background:
    Given I land the ecomerce website

  @ErrorValidation
  Scenario Outline: Error validation test
    Given login with <username> and <password>
    Then "Incorrect email or password." is displayed landing page

    Examples:
      | username              | password  | 
      | testemail12@gmail.com | Passwd123 |
