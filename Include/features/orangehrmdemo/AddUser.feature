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
Feature: Add User at OrangeHRM demo
  I want to add user

  @tag1
  Scenario Outline: Success Add User
    Given The OrangeHRM demo URL
    When I input <username> and <password> in the fields
    And I click login button
    Then Dashboard page will be showed
    Then I click admin on side panel
    Then I click add user button
    Then I click user role
    Then I click user role admin
    Then I click status
    Then I click enabled
    Then I click employee name
    When I input <employeename> auto complete
    Then I click auto complete
    When I fill in the <Username> <Password> and <Confirmpassword> correctly
    And I click save button
    
     Examples: 
      | username  | password ||employeename|Username|Password|Confirmpassword|
      | Admin 		| admin123 ||Rah				 |dgzakkk |dgzakkk1|dgzakkk1			 |