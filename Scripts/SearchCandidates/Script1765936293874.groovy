import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys


static def testObject(String xpath) {
	TestObject obj = new TestObject().addProperty('xpath', ConditionType.EQUALS, xpath)
	
	return obj
}

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.OrangeHRM)

WebUI.sendKeys(findTestObject('Login/usernamefields'), 'Admin')

WebUI.sendKeys(findTestObject('Login/passwordfields'), 'admin123')

WebUI.click(findTestObject('Login/loginbtn'))

WebUI.waitForElementPresent(findTestObject('Dashboard/dropdowntab'),1)
WebUI.delay(2)

WebUI.click(findTestObject('Dashboard/recruitment'))

WebUI.click(findTestObject('Recruitment/jobtitle'))
WebUI.delay(1)

WebUI.click(testObject("//div[@role='option']//span[text()='Software Engineer']"))
WebUI.delay(2)

WebUI.click(findTestObject('Recruitment/searchbtn'))

WebUI.closeBrowser()