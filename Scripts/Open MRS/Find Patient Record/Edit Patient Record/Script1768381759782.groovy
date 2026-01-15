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
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement

WebUI.click(findTestObject('Global Patient Record/button find patient record'))

WebUI.verifyElementPresent(findTestObject('Global Patient Record/Verify Find Patient Record'), 3)

WebUI.setText(findTestObject('Global Patient Record/Patient Search'), name)

String patientName = WebUI.getText(findTestObject('Global Patient Record/Verify Name'))

WebUI.verifyElementText(findTestObject('Global Patient Record/Verify Name'), patientName)

WebUI.click(findTestObject('Global Patient Record/Verify Name'))

WebUI.delay(3)

List<WebElement> headers = DriverFactory.getWebDriver().findElements(By.xpath('//div[@class="info-header"]//h3'))

List<String> actualList = headers.collect({ 
        it.getText().trim()
    })

println('ACTUAL LIST:')

println(actualList)

List<String> expectedList = ['DIAGNOSES', 'RECENT VISITS', 'LATEST OBSERVATIONS', 'FAMILY', 'HEALTH TREND SUMMARY', 'CONDITIONS'
    , 'WEIGHT GRAPH', 'ATTACHMENTS', 'ALLERGIES', 'VITALS', 'APPOINTMENTS']

assert actualList.size() == expectedList.size()

assert actualList.containsAll(expectedList)

WebUI.click(findTestObject('Global Patient Record/button edit detail'))

WebUI.verifyElementPresent(findTestObject('Global Patient Record/Verify Label Given'), 3)

WebUI.click(findTestObject('Global Patient Record/Next button'))

WebUI.click(findTestObject('Global Patient Record/Option Gender'))

String Gender = WebUI.getText(findTestObject('Global Patient Record/Option Gender'))

WebUI.click(findTestObject('Global Patient Record/Next button'))

WebUI.clearText(findTestObject('Global Patient Record/Bday Field'))

WebUI.setText(findTestObject('Global Patient Record/Bday Field'), date)

WebUI.selectOptionByLabel(findTestObject('Global Patient Record/Month'), month, false)

WebUI.clearText(findTestObject('Global Patient Record/year'))

WebUI.setText(findTestObject('Global Patient Record/year'), year)

WebUI.click(findTestObject('Global Patient Record/Next button'))

WebUI.verifyElementText(findTestObject('Global Patient Record/Verify Gender in Confirmation'), 'Gender: ' + Gender)

WebUI.click(findTestObject('Global Patient Record/Confirm Button'))

