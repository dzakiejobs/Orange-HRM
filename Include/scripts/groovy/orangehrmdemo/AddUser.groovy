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
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword

import internal.GlobalVariable

import org.openqa.selenium.WebElement
import org.openqa.selenium.WebDriver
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



class AddUser {

	static def testObject(String xpath) {
		TestObject obj = new TestObject().addProperty('xpath', ConditionType.EQUALS, xpath)
		return obj
	}

	/**
	 * The step definitions below match with Katalon sample Gherkin steps
	 */
	@Then("I click admin on side panel")
	def clickadmin() {
		WebUI.click(findTestObject('Dashboard/adminspanrows'))
	}
	@Then("I click add user button")
	def clickadduser() {
		WebUI.click(findTestObject('SuperAdmin/Admin/Usermanagement/adduser'))
	}
	@Then("I click user role")
	def clickuserrole() {
		WebUI.click(findTestObject('SuperAdmin/Admin/Usermanagement/userrole'))
	}
	@Then("I click user role admin")
	def clickadminuserrole() {
		WebUI.click(testObject("//div[@role='option']//span[text()='Admin']"))
	}
	@Then("I click status")
	def clickstats() {
		WebUI.click(findTestObject('SuperAdmin/Admin/Usermanagement/status'))
	}
	@Then("I click enabled")
	def clickenabled(){
		WebUI.click(testObject("//div[@role='option']//span[text()='Enabled']"))
	}
	@Then("I click employee name")
	def clickemployeename(){
		WebUI.click(findTestObject('SuperAdmin/Admin/Usermanagement/employeename'))
	}
	@When("I input (.*) auto complete")
	def inputemployeename(String employeename) {
		WebUI.sendKeys(findTestObject('SuperAdmin/Admin/Usermanagement/employeename'), employeename)
	}
	@Then("I click auto complete")
	def clickautotext(){
		WebUI.click(testObject("//div[@role='option' and contains(., 'Rahul  Das')]"))
	}
	@When("I fill in the (.*) (.*) and (.*) correctly")
	def inputunamepwconfpw(String Username, Password, Confirmpassword) {
		WebUI.sendKeys(findTestObject('SuperAdmin/Admin/Usermanagement/username'), Username)
		WebUI.delay(1)

		WebUI.sendKeys(findTestObject('SuperAdmin/Admin/Usermanagement/password'), Password)

		WebUI.sendKeys(findTestObject('SuperAdmin/Admin/Usermanagement/confirmpassword'), Confirmpassword)
	}
	@And("I click save button")
	def clicksavebtn(){
		WebUI.click(findTestObject('SuperAdmin/Admin/Usermanagement/savebtn'))
		WebUI.closeBrowser()
	}
}