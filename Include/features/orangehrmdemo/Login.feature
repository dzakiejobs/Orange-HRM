#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template
@tag
Feature: Login
  I want to Login at OrangeHRM demo

  @tag1
  Scenario Outline: Success Login
    Given The OrangeHRM demo URL
    When I input <username> and <password> in the fields
    And I click login button
    Then Dashboard page will be showed

    Examples: 
      | username  | password |
      | Admin 		| admin123 |
      
   @tag2
  Scenario Outline: Failed Login
    Given The OrangeHRM demo URL
    When I input <username> and <password> in the fields
    And I click login button
    Then The <errorMessage> will be showed

    Examples: 
      | username  | password | errorMessage				|
      | 			 		| 				 | Required		 				|
      |Admin			|					 | Required		 				|
      |						|admin123	 | Required	   				|
      |ffff				|ffff			 | Invalid credentials|