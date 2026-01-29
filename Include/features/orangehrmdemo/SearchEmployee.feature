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
Feature: Search Employee on PIM
  I want to search employee

  @tag1
  Scenario Outline: Search Employee By Employee Name
    Given The OrangeHRM demo URL
    When I input <username> and <password> in the fields
    And I click login button
    Then Dashboard page will be showed
    Then I click PIM on side panel
    Then I click employee name fields
    When I fill <employeename> autocomplete
    Then I click Rahul Das
    And I click search button employee

    Examples: 
      | username  | password | employeename  |
      | Admin		  | admin123 | Rah 					 |