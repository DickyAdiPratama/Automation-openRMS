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

WebUI.click(findTestObject('Register a Patient/Button Register a Patient'))

WebUI.verifyElementText(findTestObject('Register a Patient/Verify title register'), title)

CustomKeywords.'RegisterPatient.inputnama'(namadepan, namatengah, namabelakang)

CustomKeywords.'RegisterPatient.selectgender'(gender)

CustomKeywords.'RegisterPatient.inputtanggal'(date, month, year)

WebUI.verifyElementPresent(findTestObject('Register a Patient/verify patient address'), 3)

CustomKeywords.'RegisterPatient.inputaddress'(address1, address2, city, state, country, postalcode)

CustomKeywords.'RegisterPatient.inputphonenumber'(phone)

CustomKeywords.'RegisterPatient.inputrelationship'(relation, personname)

WebUI.click(findTestObject('Register a Patient/Button Submit'))

