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



class AddEmployee {
	/**
	 * The step definitions below match with Katalon sample Gherkin steps
	 */
	@Then ("I click PIM on side panel")
	def clickpim(){
		WebUI.click(findTestObject('Dashboard/PIM'))
		WebUI.delay(1)
	}
	@Then ("I click add employee button")
	def clickadd(){
		WebUI.click(findTestObject('PIM/addemployee'))
		WebUI.delay(1)
	}
	@When ("I fill (.*) (.*) (.*) and (.*) on employee form")
	def fillfnamemidnamelnameemployeeid(String firstname, middlename, lastname, employeeid){

		WebUI.sendKeys(findTestObject('PIM/Addemployeeform/firstnamefields'), firstname)

		WebUI.sendKeys(findTestObject('PIM/Addemployeeform/middlenamefields'), middlename)

		WebUI.sendKeys(findTestObject('PIM/Addemployeeform/lastnamefields'), lastname)

		WebUI.sendKeys(findTestObject('PIM/Addemployeeform/employeeid'), employeeid)
	}
	@Then ("I click rounded swtich login details")
	def clicklogindetails() {
		WebUI.click(findTestObject('PIM/Addemployeeform/switchinputlogindetails'))
	}

	@When ("I fill in the (.*) (.*) and (.*) according to requirements")
	def fillunamepwandconfpw(String Username, Password, Confirmpassword) {
		WebUI.sendKeys(findTestObject('PIM/Addemployeeform/usernamefields'), Username)

		WebUI.sendKeys(findTestObject('PIM/Addemployeeform/passwordfields'), Password)

		WebUI.sendKeys(findTestObject('PIM/Addemployeeform/confirmpasswordfields'), Confirmpassword)
	}
	@And ("I click save button employee")
	def clicksavebtnemployee() {
		WebUI.click(findTestObject('PIM/Addemployeeform/savebtn'))
	}
}