package orangehrmdemo
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.checkpoint.CheckpointFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testcase.TestCaseFactory
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

import org.openqa.selenium.WebElement
import org.openqa.selenium.WebDriver
import org.eclipse.persistence.jpa.jpql.parser.ConditionalTermBNF
import org.openqa.selenium.By

import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.webui.driver.DriverFactory

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObjectProperty

import com.kms.katalon.core.mobile.helper.MobileElementCommonHelper
import com.kms.katalon.core.util.KeywordUtil

import com.kms.katalon.core.webui.exception.WebElementNotFoundException

import cucumber.api.java.en.And
import cucumber.api.java.en.Given
import cucumber.api.java.en.Then
import cucumber.api.java.en.When
import groovy.transform.ConditionalInterrupt



class Login {

	static def testObject(String xpath) {
		TestObject obj = new TestObject().addProperty('xpath', ConditionType.EQUALS, xpath)
		return obj
	}

	/**
	 * The step definitions below match with Katalon sample Gherkin steps
	 */
	@Given("The OrangeHRM demo URL")
	def orangehrmurl() {
		WebUI.openBrowser('')

		WebUI.maximizeWindow()

		WebUI.navigateToUrl(GlobalVariable.OrangeHRM)
	}

	@When("I input (.*) and (.*) in the fields")
	def inputunameandpw(String username, password) {
		WebUI.sendKeys(findTestObject('Login/usernamefields'), username)
		WebUI.sendKeys(findTestObject('Login/passwordfields'), password)
	}

	@And("I click login button")
	def clickloginbtn() {
		WebUI.click(findTestObject('Login/loginbtn'))
	}

	@Then("Dashboard page will be showed")
	def dashboardpage() {
		WebUI.waitForElementPresent(findTestObject('Dashboard/dropdowntab'), 0)
	}

	@Then("The (.*) will be showed")
	def errormsg(String errorMessage) {
		if(errorMessage == 'Required') {
			WebUI.verifyElementText(testObject("//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']"), errorMessage)
		} else {
			WebUI.verifyElementText(findTestObject('Login/invalidcred'), errorMessage)

			WebUI.closeBrowser()
		}
	}
}