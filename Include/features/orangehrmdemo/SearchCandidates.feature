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
Feature: Search Candidates On Recruitment
  I want to search candidates

  @tag1
  Scenario Outline: Search Candidates By Job Title
    Given The OrangeHRM demo URL
    When I input <username> and <password> in the fields
    And I click login button
    Then Dashboard page will be showed
    Then I click recruitment on side panel
    Then I click job title
    Then I click Software Engineer
    And I click search button

    Examples: 
      | username  | password |
      | Admin 		| admin123 |