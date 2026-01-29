import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import javax.xml.bind.annotation.XmlElementDecl.GLOBAL

import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.OrangeHRM)

WebUI.sendKeys(findTestObject('Login/usernamefields'), 'Admin')

WebUI.sendKeys(findTestObject('Login/passwordfields'), 'admin123')

WebUI.click(findTestObject('Login/loginbtn'))

WebUI.waitForElementPresent(findTestObject('Dashboard/dropdowntab'),1)
WebUI.delay(2)

WebUI.click(findTestObject('Dashboard/PIM'))
WebUI.delay(1)

WebUI.click(findTestObject('PIM/addemployee'))
WebUI.delay(1)

WebUI.sendKeys(findTestObject('PIM/Addemployeeform/firstnamefields'), 'dede')

WebUI.sendKeys(findTestObject('PIM/Addemployeeform/middlenamefields'), 'ghulam')

WebUI.sendKeys(findTestObject('PIM/Addemployeeform/lastnamefields'), 'zakie')

WebUI.sendKeys(findTestObject('PIM/Addemployeeform/employeeid'), '122')

WebUI.click(findTestObject('PIM/Addemployeeform/switchinputlogindetails'))

WebUI.sendKeys(findTestObject('PIM/Addemployeeform/usernamefields'), 'deguls')

WebUI.sendKeys(findTestObject('PIM/Addemployeeform/passwordfields'), 'deguls1')

WebUI.sendKeys(findTestObject('PIM/Addemployeeform/confirmpasswordfields'), 'deguls1')

WebUI.click(findTestObject('PIM/Addemployeeform/savebtn'))

WebUI.closeBrowser()