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
Feature: Add Employee
  I want to add employee

  @tag1
  Scenario Outline: Success Add Employee
    Given The OrangeHRM demo URL
    When I input <username> and <password> in the fields
    And I click login button
    Then Dashboard page will be showed
    Then I click PIM on side panel
    Then I click add employee button
    When I fill <firstname> <middlename> <lastname> and <employeeid> on employee form
    Then I click rounded swtich login details
    When I fill in the <Username> <Password> and <Confirmpassword> according to requirements
    And I click save button employee

    Examples: 
      | username  | password ||firstname|middlename|lastname|employeeid|Username|Password|Confirmpassword|
      | Admin 		| admin123 ||dede			|ghulam		 |zakie	  |122			 |deguls  |deguls1 |deguls1				 |